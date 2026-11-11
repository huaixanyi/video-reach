from fastapi import APIRouter
from pydantic import BaseModel
from typing import List

router = APIRouter()

class ScriptScene(BaseModel):
    index: int
    duration: int
    shot: str
    visual: str
    voiceover: str
    subtitle: str

class ScriptResponse(BaseModel):
    title: str
    duration: int
    cta: str
    scenes: List[ScriptScene]

class ScriptRequest(BaseModel):
    topic: str
    industry: str

@router.post("/generate", response_model=ScriptResponse)
def generate_script(req: ScriptRequest):
    return ScriptResponse(
        title=req.topic,
        duration=25,
        cta="点击左下角专属优惠，限量50份手慢无！",
        scenes=[
            ScriptScene(index=1, duration=3, shot="黄金3秒特写", visual="视觉高能冲击镜头", voiceover="千万别在饭点刷到这个视频！", subtitle="同城隐藏美味！"),
            ScriptScene(index=2, duration=7, shot="核心工艺与细节", visual="手撕多汁肉质与冒泡特写", voiceover="每天现熬6小时秘制配方，原汁原味", subtitle="现烤现做绝不预制"),
            ScriptScene(index=3, duration=15, shot="团购福利引导", visual="店内打卡与福利结算", voiceover="点击下方同城优惠券，到店立享双人套餐半价", subtitle="同城限时专属特惠")
        ]
    )
