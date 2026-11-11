"""
VideoReach AI - 视频渲染流水线 API
提供异步渲染提交、渲染进度轮询、TTS 音色预设与 BGM 音乐库接口
"""
import uuid
import asyncio
from fastapi import APIRouter, BackgroundTasks, HTTPException
from pydantic import BaseModel, Field
from typing import List, Optional, Dict, Any
from app.video_engine.renderer import renderer
from app.speech_engine.tts_service import TTSService

router = APIRouter()

class RenderTaskRequest(BaseModel):
    project_id: str = Field(..., description="视频工程ID")
    title: str = Field(..., description="视频工程标题")
    voiceover_text: str = Field(..., description="视频旁白/口播文案（按分镜顺序串联）")
    tts_voice: str = Field("zh-CN-YunxiNeural", description="TTS 音色预设标识")
    tts_speed: float = Field(1.15, description="配音语速 (0.8 - 1.5)")
    bgm_track: str = Field("upbeat_food", description="商用背景音乐标识")
    bgm_volume: float = Field(0.18, description="背景音量 (0.05 - 0.5)")
    watermark_text: str = Field("鹿鸣炭火烤肉 · 万达旗舰店", description="品牌水印文本")
    subtitle_style: str = Field("COMMERCIAL_YELLOW", description="字幕花字样式")

class RenderTaskResponse(BaseModel):
    task_id: str
    project_id: str
    status: str
    message: str

@router.post("/render", response_model=RenderTaskResponse)
async def trigger_render(req: RenderTaskRequest):
    """
    提交异步视频渲染任务
    """
    task_id = f"TASK-{uuid.uuid4().hex[:12].upper()}"
    
    # 在后台异步启动渲染流水线
    asyncio.create_task(
        renderer.run_render_pipeline(
            task_id=task_id,
            project_id=req.project_id,
            title=req.title,
            voiceover_text=req.voiceover_text,
            tts_voice=req.tts_voice,
            tts_speed=req.tts_speed,
            bgm_track=req.bgm_track,
            bgm_volume=req.bgm_volume,
            watermark_text=req.watermark_text,
            subtitle_style=req.subtitle_style
        )
    )

    return RenderTaskResponse(
        task_id=task_id,
        project_id=req.project_id,
        status="QUEUED",
        message="视频生产流水线已启动，请轮询任务状态获取最新进度"
    )

@router.get("/status/{task_id}")
async def get_render_status(task_id: str):
    """
    获取视频渲染任务进度与实时流水线状态
    """
    status = renderer.get_task_status(task_id)
    if not status:
        # 兼容示范任务
        if task_id.startswith("TASK-20261105"):
            return {
                "task_id": task_id,
                "project_id": "PROJ-20261105-001",
                "stage": "COMPLETED",
                "progress": 100,
                "stage_message": "全轨道合成完成，已压制 1080x1920 60FPS H.264 商业成片",
                "output_video_url": "https://images.unsplash.com/photo-1544025162-d76694265947?w=1080",
                "duration_seconds": 18.2
            }
        raise HTTPException(status_code=404, detail=f"渲染任务不存在: {task_id}")

    return status

@router.get("/voices")
async def list_tts_voices():
    """
    获取平台预置商业 Edge-TTS 音色库
    """
    return TTSService.get_supported_voices()

@router.get("/bgms")
async def list_bgm_tracks():
    """
    获取商用全版权 BGM 音乐库
    """
    return renderer.get_bgm_catalog()
