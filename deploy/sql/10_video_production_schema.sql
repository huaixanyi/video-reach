-- =========================================================================
-- VideoReach AI - 06. 视频生产与渲染调度子系统 Schema 增量演进 (PostgreSQL 16)
-- 包含：视频工程表升级、异步渲染任务表升级、TTS 音色预设表、商用版权 BGM 库
-- =========================================================================

-- 1. 升级视频工程主表 vd_video_project
ALTER TABLE vd_video_project ADD COLUMN IF NOT EXISTS merchant_id BIGINT DEFAULT 1;
ALTER TABLE vd_video_project ADD COLUMN IF NOT EXISTS store_id BIGINT DEFAULT 1;
ALTER TABLE vd_video_project ADD COLUMN IF NOT EXISTS topic_id BIGINT;
ALTER TABLE vd_video_project ADD COLUMN IF NOT EXISTS resolution VARCHAR(32) DEFAULT '1080x1920';
ALTER TABLE vd_video_project ADD COLUMN IF NOT EXISTS fps DOUBLE PRECISION DEFAULT 60.0;
ALTER TABLE vd_video_project ADD COLUMN IF NOT EXISTS bgm_track VARCHAR(128) DEFAULT 'upbeat_food';
ALTER TABLE vd_video_project ADD COLUMN IF NOT EXISTS bgm_volume DOUBLE PRECISION DEFAULT 0.18;
ALTER TABLE vd_video_project ADD COLUMN IF NOT EXISTS tts_voice VARCHAR(64) DEFAULT 'zh-CN-YunxiNeural';
ALTER TABLE vd_video_project ADD COLUMN IF NOT EXISTS tts_speed DOUBLE PRECISION DEFAULT 1.15;
ALTER TABLE vd_video_project ADD COLUMN IF NOT EXISTS watermark_text VARCHAR(128) DEFAULT '鹿鸣炭火烤肉 · 万达旗舰店';
ALTER TABLE vd_video_project ADD COLUMN IF NOT EXISTS subtitle_style VARCHAR(64) DEFAULT 'COMMERCIAL_YELLOW';
ALTER TABLE vd_video_project ADD COLUMN IF NOT EXISTS video_url TEXT;
ALTER TABLE vd_video_project ADD COLUMN IF NOT EXISTS cover_url TEXT;
ALTER TABLE vd_video_project ADD COLUMN IF NOT EXISTS duration DOUBLE PRECISION DEFAULT 28.5;
ALTER TABLE vd_video_project ADD COLUMN IF NOT EXISTS file_size BIGINT DEFAULT 45200000;
ALTER TABLE vd_video_project ADD COLUMN IF NOT EXISTS updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP;

CREATE INDEX IF NOT EXISTS idx_vd_proj_tenant_merchant ON vd_video_project (tenant_id, merchant_id);

-- 2. 升级异步渲染任务表 vd_render_task
ALTER TABLE vd_render_task ADD COLUMN IF NOT EXISTS merchant_id BIGINT DEFAULT 1;
ALTER TABLE vd_render_task ADD COLUMN IF NOT EXISTS stage VARCHAR(32) DEFAULT 'QUEUED';
ALTER TABLE vd_render_task ADD COLUMN IF NOT EXISTS stage_message VARCHAR(255);
ALTER TABLE vd_render_task ADD COLUMN IF NOT EXISTS output_video_url TEXT;
ALTER TABLE vd_render_task ADD COLUMN IF NOT EXISTS started_at TIMESTAMPTZ;
ALTER TABLE vd_render_task ADD COLUMN IF NOT EXISTS completed_at TIMESTAMPTZ;
ALTER TABLE vd_render_task ADD COLUMN IF NOT EXISTS duration_seconds DOUBLE PRECISION;

-- 3. 创建 TTS 音色预设表
CREATE TABLE IF NOT EXISTS vd_voice_preset (
    id VARCHAR(64) PRIMARY KEY,
    voice_id VARCHAR(64) NOT NULL,
    name VARCHAR(64) NOT NULL,
    gender VARCHAR(16) NOT NULL,
    style_tag VARCHAR(64) NOT NULL,
    description VARCHAR(255),
    sample_text VARCHAR(255),
    recommended_speed DOUBLE PRECISION DEFAULT 1.15
);

-- 4. 创建商用版权 BGM 库表
CREATE TABLE IF NOT EXISTS vd_bgm_track (
    id VARCHAR(64) PRIMARY KEY,
    track_id VARCHAR(64) NOT NULL,
    name VARCHAR(64) NOT NULL,
    category VARCHAR(64) NOT NULL,
    tempo VARCHAR(32),
    default_volume DOUBLE PRECISION DEFAULT 0.18,
    commercial_license VARCHAR(64) DEFAULT 'FULL_COMMERCIAL',
    duration INT DEFAULT 30
);

-- 5. 初始化种子数据：TTS 音色库与 BGM 音乐库
INSERT INTO vd_voice_preset (id, voice_id, name, gender, style_tag, description, sample_text, recommended_speed)
VALUES
('VOICE-01', 'zh-CN-YunxiNeural', '云希 (探店老饕)', 'MALE', '热情探店 / 强节奏吸睛', '声音清脆、穿透力强，最适合前3秒反常识钩子与狂欢氛围营造', '别再瞎点单了！今天老饕带你解锁这家藏在万达的现切炭火烤肉！', 1.15),
('VOICE-02', 'zh-CN-XiaoxiaoNeural', '晓晓 (闺蜜探店)', 'FEMALE', '亲切自然 / 闺蜜日常', '温暖亲和、语调轻快，适合女性聚餐、轻奢下午茶与双人特惠种草', '人均才三十几块，能吃到正宗雪花牛肉？快艾特你的饭搭子一起来薅羊毛！', 1.10),
('VOICE-03', 'zh-CN-YunjianNeural', '云健 (主厨质感)', 'MALE', '专业沉稳 / 深度背书', '低沉磁性、权威感强，专用于大锅熬汤、独家秘方与品质背书分镜', '每天清晨六点文火慢熬，六个小时只为这一碗浓郁果香秘酱。', 1.05),
('VOICE-04', 'zh-CN-YunyangNeural', '云扬 (活动促销)', 'MALE', '高燃逼单 / 紧迫感CTA', '激昂有力、节奏极快，专门用于结尾满减券领券与限时倒计时催单', '全店通兑满200立减40，限时发放30张！左下角速领到店核销！', 1.20)
ON CONFLICT (id) DO NOTHING;

INSERT INTO vd_bgm_track (id, track_id, name, category, tempo, default_volume, commercial_license, duration)
VALUES
('BGM-01', 'upbeat_food', '欢快炭火探店律动', '美食探店', '快速欢快 (128 BPM)', 0.18, '商用全版权永久授权', 32),
('BGM-02', 'chill_lofi', '午后慵懒烧烤小调', '温馨轻奢', '舒缓轻松 (95 BPM)', 0.15, '商用全版权永久授权', 35),
('BGM-03', 'dynamic_trap', '高燃街头嘻哈节奏', '年轻潮酷', '动感爆点 (135 BPM)', 0.16, '商用全版权永久授权', 28),
('BGM-04', 'acoustic_guitar', '温暖吉他老饕叙事', '真挚匠心', '中速质感 (105 BPM)', 0.17, '商用全版权永久授权', 30)
ON CONFLICT (id) DO NOTHING;

-- 6. 预置已渲染生产完成的示范商业视频工程
INSERT INTO vd_video_project (
    id, tenant_id, merchant_id, store_id, title, script_id, topic_id,
    aspect_ratio, resolution, fps, bgm_track, bgm_volume, tts_voice, tts_speed,
    watermark_text, subtitle_style, status, video_url, cover_url, duration, file_size
) VALUES
(
    'PROJ-20261105-001', 'tenant_default', 1, 1,
    '【反常识探店】为什么这家炭火烤肉店从不推荐招牌肥牛？老饕吃法全公开',
    1, 1, '9:16', '1080x1920', 60.0, 'upbeat_food', 0.18, 'zh-CN-YunxiNeural', 1.15,
    '鹿鸣炭火烤肉 · 高新万达旗舰店', 'COMMERCIAL_YELLOW', 'COMPLETED',
    'https://images.unsplash.com/photo-1544025162-d76694265947?w=1080',
    'https://images.unsplash.com/photo-1544025162-d76694265947?w=800&auto=format&fit=crop&q=80',
    28.5, 48200000
),
(
    'PROJ-20261105-002', 'tenant_default', 1, 1,
    '【穷鬼套餐挑战】人均39在万达吃到撑？主厨亲传3步薅老板羊毛攻略',
    2, 2, '9:16', '1080x1920', 60.0, 'upbeat_food', 0.18, 'zh-CN-XiaoxiaoNeural', 1.10,
    '鹿鸣炭火烤肉 · 高新万达旗舰店', 'COMMERCIAL_YELLOW', 'COMPLETED',
    'https://images.unsplash.com/photo-1555939594-58d7cb561ad1?w=1080',
    'https://images.unsplash.com/photo-1555939594-58d7cb561ad1?w=800&auto=format&fit=crop&q=80',
    24.0, 39600000
),
(
    'PROJ-20261105-003', 'tenant_default', 1, 1,
    '【主厨私房揭秘】每天现熬6小时秘制蘸料配方全部公开，拌鞋底都香！',
    3, 3, '9:16', '1080x1920', 60.0, 'chill_lofi', 0.15, 'zh-CN-YunjianNeural', 1.05,
    '鹿鸣炭火烤肉 · 高新万达旗舰店', 'COMMERCIAL_WHITE', 'COMPLETED',
    'https://images.unsplash.com/photo-1504674900247-0877df9cc836?w=1080',
    'https://images.unsplash.com/photo-1504674900247-0877df9cc836?w=800&auto=format&fit=crop&q=80',
    31.2, 53100000
)
ON CONFLICT (id) DO NOTHING;

-- 7. 预置渲染任务记录
INSERT INTO vd_render_task (
    id, project_id, tenant_id, merchant_id, stage, progress,
    stage_message, output_video_url, started_at, completed_at, duration_seconds
) VALUES
(
    'TASK-20261105-001', 'PROJ-20261105-001', 'tenant_default', 1, 'COMPLETED', 100,
    '全轨道合成完成，已压制 1080x1920 60FPS H.264 商业成片',
    'https://images.unsplash.com/photo-1544025162-d76694265947?w=1080',
    CURRENT_TIMESTAMP - INTERVAL '15 minutes', CURRENT_TIMESTAMP - INTERVAL '14 minutes 42 seconds', 18.2
),
(
    'TASK-20261105-002', 'PROJ-20261105-002', 'tenant_default', 1, 'COMPLETED', 100,
    '全轨道合成完成，已压制 1080x1920 60FPS H.264 商业成片',
    'https://images.unsplash.com/photo-1555939594-58d7cb561ad1?w=1080',
    CURRENT_TIMESTAMP - INTERVAL '35 minutes', CURRENT_TIMESTAMP - INTERVAL '34 minutes 44 seconds', 16.5
)
ON CONFLICT (id) DO NOTHING;
