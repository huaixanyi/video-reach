from fastapi import APIRouter
from pydantic import BaseModel
from typing import List, Optional

router = APIRouter()

class TopicRequest(BaseModel):
    industry: str
    target_audience: Optional[str] = "同城年轻消费者"
    keywords: List[str] = []

class TopicItem(BaseModel):
    title: str
    hook: str
    score: int
    tag: str

@router.post("/generate", response_model=List[TopicItem])
def generate_topics(req: TopicRequest):
    return [
        TopicItem(
            title=f"【爆款探店】{req.industry}老板最不想让你知道的3个隐藏福利！",
            hook="“90%的本地人都不知道，点这一道菜居然可以直接减免……”",
            score=94,
            tag="争议好奇"
        ),
        TopicItem(
            title=f"【穷鬼攻略】人均39在商圈玩转{req.industry}，不花冤枉钱！",
            hook="“别再当大冤种了！教你用一份快餐钱体验高端服务……”",
            score=91,
            tag="性价比"
        )
    ]
