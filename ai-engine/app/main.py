"""
VideoReach AI - AI Engine & Video Rendering Core
FastAPI 驱动的 AI 选题策划、脚本生成、素材理解与视频处理服务
"""
from fastapi import FastAPI
from fastapi.middleware.cors import CORSMiddleware
from fastapi.staticfiles import StaticFiles
from app.api import topic, script, material, video
from app.video_engine.renderer import RENDER_OUTPUT_DIR

app = FastAPI(
    title="VideoReach AI - AI Engine",
    description="Python AI与视频处理引擎：Agent工作流、RAG知识库、ASR/TTS与自动化剪辑渲染",
    version="1.0.0"
)

# 允许跨域（方便本地开发协同）
app.add_middleware(
    CORSMiddleware,
    allow_origins=["*"],
    allow_credentials=True,
    allow_methods=["*"],
    allow_headers=["*"],
)

# 注册 API 路由
app.include_router(topic.router, prefix="/api/v1/ai/topics", tags=["AI选题策划"])
app.include_router(script.router, prefix="/api/v1/ai/scripts", tags=["AI脚本生成"])
app.include_router(material.router, prefix="/api/v1/ai/materials", tags=["素材理解与匹配"])
app.include_router(video.router, prefix="/api/v1/ai/videos", tags=["视频剪辑与渲染"])

# 静态资源挂载：视频成片、配音与字幕
app.mount("/renders", StaticFiles(directory=RENDER_OUTPUT_DIR), name="renders")

@app.get("/")
def root():
    return {
        "service": "VideoReach AI Engine",
        "status": "healthy",
        "version": "1.0.0",
        "capabilities": [
            "topic_engine",
            "script_engine",
            "media_engine",
            "speech_engine",
            "video_engine"
        ]
    }

@app.get("/health")
def health_check():
    return {"status": "UP"}

if __name__ == "__main__":
    import uvicorn
    uvicorn.run("app.main:app", host="0.0.0.0", port=8002, reload=True)
