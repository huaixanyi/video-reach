from fastapi import APIRouter
from pydantic import BaseModel
from typing import List

router = APIRouter()

class MatchRequest(BaseModel):
    script_keywords: List[str]
    tenant_id: str

@router.post("/match")
def match_materials(req: MatchRequest):
    return {
        "status": "success",
        "matched_assets": [
            {"asset_id": "ASSET-001", "name": "店面外观4K.mp4", "score": 0.95},
            {"asset_id": "ASSET-018", "name": "招牌特写微距.mp4", "score": 0.92}
        ]
    }
