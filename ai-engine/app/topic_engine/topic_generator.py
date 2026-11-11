"""
AI 选题生成器 (Topic Generator)
基于 RAG 检索商户行业知识库与同城热点趋势生成高完播选题
"""
class TopicGenerator:
    def generate(self, industry: str, prompt: str):
        return {
            "topic": f"【{industry}热点】{prompt}",
            "hook": "黄金3秒钩子：揭秘90%人不知道的内幕",
            "priority": 90
        }
