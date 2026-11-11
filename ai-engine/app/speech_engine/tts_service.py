"""
VideoReach AI - 商业语音合成与字幕时间轴生成引擎 (TTS Engine)
基于 Edge-TTS 实现多音色探店配音合成与毫秒级逐词时间戳提取
"""
import os
import asyncio
from typing import List, Dict, Any, Optional
import edge_tts

VOICE_CATALOG = {
    "zh-CN-YunxiNeural": {
        "id": "zh-CN-YunxiNeural",
        "name": "云希 (探店老饕)",
        "gender": "MALE",
        "style": "热情探店 / 强节奏吸睛",
        "recommended_speed": 1.15,
        "sample": "别再瞎点单了！今天老饕带你解锁这家藏在万达的现切炭火烤肉！"
    },
    "zh-CN-XiaoxiaoNeural": {
        "id": "zh-CN-XiaoxiaoNeural",
        "name": "晓晓 (闺蜜探店)",
        "gender": "FEMALE",
        "style": "亲切自然 / 闺蜜日常",
        "recommended_speed": 1.10,
        "sample": "人均才三十几块，能吃到正宗雪花牛肉？快艾特你的饭搭子一起来薅羊毛！"
    },
    "zh-CN-YunjianNeural": {
        "id": "zh-CN-YunjianNeural",
        "name": "云健 (主厨质感)",
        "gender": "MALE",
        "style": "专业沉稳 / 深度背书",
        "recommended_speed": 1.05,
        "sample": "每天清晨六点文火慢熬，六个小时只为这一碗浓郁果香秘酱。"
    },
    "zh-CN-YunyangNeural": {
        "id": "zh-CN-YunyangNeural",
        "name": "云扬 (活动促销)",
        "gender": "MALE",
        "style": "高燃逼单 / 紧迫感CTA",
        "recommended_speed": 1.20,
        "sample": "全店通兑满200立减40，限时发放30张！左下角速领到店核销！"
    }
}

class TTSService:
    @staticmethod
    def get_supported_voices() -> List[Dict[str, Any]]:
        return list(VOICE_CATALOG.values())

    @staticmethod
    def _format_rate(speed: float) -> str:
        diff_pct = int(round((speed - 1.0) * 100))
        if diff_pct >= 0:
            return f"+{diff_pct}%"
        else:
            return f"{diff_pct}%"

    @classmethod
    async def synthesize(
        cls,
        text: str,
        voice: str = "zh-CN-YunxiNeural",
        speed: float = 1.15,
        output_audio_path: str = "output_tts.mp3",
        output_subtitle_path: Optional[str] = None
    ) -> Dict[str, Any]:
        """
        合成人声语音并输出音频与字幕
        """
        os.makedirs(os.path.dirname(os.path.abspath(output_audio_path)), exist_ok=True)
        rate_str = cls._format_rate(speed)
        
        communicate = edge_tts.Communicate(text=text, voice=voice, rate=rate_str)
        word_boundaries = []
        audio_bytes = bytearray()

        async for chunk in communicate.stream():
            if chunk["type"] == "audio":
                audio_bytes.extend(chunk["data"])
            elif chunk["type"] == "WordBoundary":
                # offset and duration in 100ns units (ticks)
                offset_sec = chunk["offset"] / 10_000_000.0
                duration_sec = chunk["duration"] / 10_000_000.0
                word_boundaries.append({
                    "text": chunk["text"],
                    "start": offset_sec,
                    "end": offset_sec + duration_sec,
                    "duration": duration_sec
                })

        with open(output_audio_path, "wb") as f:
            f.write(audio_bytes)

        # 估算总音频时长
        total_duration = word_boundaries[-1]["end"] if word_boundaries else 5.0
        
        # 生成标准 ASS/SRT 格式花字字幕
        subtitles_srt = cls._generate_srt(word_boundaries, text, total_duration)
        subtitles_ass = cls._generate_ass(word_boundaries, text, total_duration)

        if output_subtitle_path:
            with open(output_subtitle_path, "w", encoding="utf-8") as f:
                if output_subtitle_path.endswith(".ass"):
                    f.write(subtitles_ass)
                else:
                    f.write(subtitles_srt)

        return {
            "audio_path": output_audio_path,
            "duration": round(total_duration, 2),
            "word_count": len(text),
            "voice": voice,
            "speed": speed,
            "srt_content": subtitles_srt,
            "ass_content": subtitles_ass
        }

    @staticmethod
    def _format_timestamp_srt(seconds: float) -> str:
        hours = int(seconds // 3600)
        minutes = int((seconds % 3600) // 60)
        secs = int(seconds % 60)
        millis = int((seconds - int(seconds)) * 1000)
        return f"{hours:02d}:{minutes:02d}:{secs:02d},{millis:03d}"

    @staticmethod
    def _format_timestamp_ass(seconds: float) -> str:
        hours = int(seconds // 3600)
        minutes = int((seconds % 3600) // 60)
        secs = int(seconds % 60)
        centis = int((seconds - int(seconds)) * 100)
        return f"{hours:d}:{minutes:02d}:{secs:02d}.{centis:02d}"

    @classmethod
    def _generate_srt(cls, boundaries: List[Dict[str, Any]], raw_text: str, total_duration: float) -> str:
        """
        按句子或标点分段生成 SRT 字幕
        """
        # 如果没有逐词分界则直接按标点切分估算
        lines = []
        if boundaries and len(boundaries) > 3:
            # 每 10-15 字符合为一个字幕行
            group_words = []
            group_start = boundaries[0]["start"]
            idx = 1

            for w in boundaries:
                group_words.append(w["text"])
                # 遇到标点符号或达到长度换行
                if len("".join(group_words)) >= 10 or w["text"] in ["，", "！", "？", "。", "；", " "]:
                    seg_text = "".join(group_words).strip()
                    seg_end = w["end"]
                    if seg_text:
                        lines.append(
                            f"{idx}\n{cls._format_timestamp_srt(group_start)} --> {cls._format_timestamp_srt(seg_end)}\n{seg_text}\n"
                        )
                        idx += 1
                    group_words = []
                    group_start = seg_end

            if group_words:
                seg_text = "".join(group_words).strip()
                lines.append(
                    f"{idx}\n{cls._format_timestamp_srt(group_start)} --> {cls._format_timestamp_srt(total_duration)}\n{seg_text}\n"
                )
        else:
            lines.append(f"1\n00:00:00,000 --> {cls._format_timestamp_srt(total_duration)}\n{raw_text}\n")

        return "\n".join(lines)

    @classmethod
    def _generate_ass(cls, boundaries: List[Dict[str, Any]], raw_text: str, total_duration: float) -> str:
        """
        生成 9:16 短视频高级花字样式 ASS 字幕 (黄字黑描边、底部安全区居中)
        """
        ass_header = """[Script Info]
Title: VideoReach AI Commercial Subtitles
ScriptType: v4.00+
WrapStyle: 0
ScaledBorderAndShadow: yes
PlayResX: 1080
PlayResY: 1920

[V4+ Styles]
Format: Name, Fontname, Fontsize, PrimaryColour, SecondaryColour, OutlineColour, BackColour, Bold, Italic, Underline, StrikeOut, ScaleX, ScaleY, Spacing, Angle, BorderStyle, Outline, Shadow, Alignment, MarginL, MarginR, MarginV, Encoding
Style: CommercialYellow,Microsoft YaHei UI,72,&H0000FFFF,&H000000FF,&H00000000,&H80000000,-1,0,0,0,100,100,2,0,1,6,2,2,80,80,320,1

[Events]
Format: Layer, Start, End, Style, Name, MarginL, MarginR, MarginV, Effect, Text
"""
        dialogues = []
        if boundaries and len(boundaries) > 3:
            group_words = []
            group_start = boundaries[0]["start"]

            for w in boundaries:
                group_words.append(w["text"])
                if len("".join(group_words)) >= 10 or w["text"] in ["，", "！", "？", "。", "；", " "]:
                    seg_text = "".join(group_words).strip()
                    seg_end = w["end"]
                    if seg_text:
                        dialogues.append(
                            f"Dialogue: 0,{cls._format_timestamp_ass(group_start)},{cls._format_timestamp_ass(seg_end)},CommercialYellow,,0,0,0,,{seg_text}"
                        )
                    group_words = []
                    group_start = seg_end

            if group_words:
                seg_text = "".join(group_words).strip()
                dialogues.append(
                    f"Dialogue: 0,{cls._format_timestamp_ass(group_start)},{cls._format_timestamp_ass(total_duration)},CommercialYellow,,0,0,0,,{seg_text}"
                )
        else:
            dialogues.append(
                f"Dialogue: 0,0:00:00.00,{cls._format_timestamp_ass(total_duration)},CommercialYellow,,0,0,0,,{raw_text}"
            )

        return ass_header + "\n".join(dialogues) + "\n"
