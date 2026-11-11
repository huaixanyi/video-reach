-- ==============================================================================
-- 阶段 M5: AI 经营资料知识来源与版本追溯表 (AI Context Sources & Lineage)
-- ==============================================================================

CREATE TABLE IF NOT EXISTS ai_context_source (
    id BIGSERIAL PRIMARY KEY,
    tenant_id VARCHAR(64) NOT NULL DEFAULT 'tenant_default',
    merchant_id BIGINT NOT NULL REFERENCES merchant(id) ON DELETE CASCADE,
    source_type VARCHAR(64) NOT NULL, -- 'MERCHANT_INFO', 'BRAND_VOICE', 'STORE_NETWORK', 'PRODUCT_CATALOG', 'AUDIENCE_PROFILE', 'CAMPAIGN_OFFER'
    source_id VARCHAR(64) NOT NULL,    -- 业务关联ID，如 MCH-001, BRD-001, STR-001, PRD-001, CMP-202611-01
    title VARCHAR(255) NOT NULL,
    fact_level VARCHAR(16) NOT NULL DEFAULT 'GRADE_A', -- 'GRADE_A' (商家确认事实), 'GRADE_B' (待审草稿), 'GRADE_C' (AI推断)
    content_text TEXT NOT NULL,         -- 格式化 Markdown 事实切片，供 LLM Prompt 注入
    content_json JSONB,                -- 结构化属性
    version INT NOT NULL DEFAULT 1,
    valid_until TIMESTAMPTZ,           -- 有效期（针对营销活动与限时价格）
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_ai_ctx_tenant_mch ON ai_context_source(tenant_id, merchant_id, is_active);
CREATE INDEX IF NOT EXISTS idx_ai_ctx_type ON ai_context_source(source_type);
CREATE INDEX IF NOT EXISTS idx_ai_ctx_fact_level ON ai_context_source(fact_level);

-- ==============================================================================
-- 种子数据：为商户 1 (鹿鸣烤肉) 预建可信事实条目 (GRADE_A)
-- ==============================================================================

INSERT INTO ai_context_source (tenant_id, merchant_id, source_type, source_id, title, fact_level, content_text, content_json, version, valid_until)
VALUES
(
    'tenant_default',
    1,
    'MERCHANT_INFO',
    'MCH-001',
    '商家主体与经营资质事实',
    'GRADE_A',
    '【主体资质事实】
- 经营主体：鹿鸣餐饮管理有限公司
- 对外招牌：鹿鸣炭火烤肉
- 行业分类：餐饮美食 / 日韩烤肉 / 炭火肉料理
- 城市主场：陕西省西安市
- 品牌简介：主打现切炭火鲜肉与秘制蘸料，传承10年慢火熬制工艺，大众点评同城必吃榜标杆品牌。',
    '{"industry": "餐饮美食", "city": "西安市", "level": "GRADE_A"}'::jsonb,
    1,
    NULL
),
(
    'tenant_default',
    1,
    'BRAND_VOICE',
    'BRD-001',
    '鹿鸣烤肉 · 品牌视觉与声音调性事实',
    'GRADE_A',
    '【品牌调性与视觉规范事实】
- 品牌名称：鹿鸣炭火烤肉
- 口播标语（Slogan）：炭火慢烤现切鲜肉，每一口都是治愈烟火气
- 口吻风格：温暖烟火气、真诚质朴、食指大动的肉食专家
- 视觉主色：#E11D48 (胭脂红), #EA580C (炭火橙), #D97706 (琥珀金)
- 视频推荐口播词：["鲜肉现切", "慢火炭烤", "滋滋冒油", "爆汁鲜嫩", "聚餐首选"]
- 视频严禁违禁词：["全网第一", "绝对顶级", "假一赔万", "永久免费"]',
    '{"tone": "烟火气、热情真诚", "colors": ["#E11D48", "#EA580C", "#D97706"]}'::jsonb,
    1,
    NULL
),
(
    'tenant_default',
    1,
    'STORE_NETWORK',
    'STR-001',
    '高新万达旗舰店 · 物理POI与营业时效事实',
    'GRADE_A',
    '【线下门店与物理POI事实】
- 门店全称：鹿鸣炭火烤肉 (高新万达旗舰店)
- 详细地址：陕西省西安市雁塔区唐延路35号高新万达广场4楼402铺位
- GPS高德经纬度：108.889345, 34.221567 (高德地图已认证商户)
- 营业时间：周一至周日 11:00 - 22:30 (全天营业，支持错峰夜宵)
- 咨询预约电话：029-88886666
- 停车与交通：万达广场地下B2/B3停车场（就餐免费停车2小时）',
    '{"storeCode": "STR-XA-001", "city": "西安市", "district": "雁塔区"}'::jsonb,
    1,
    NULL
),
(
    'tenant_default',
    1,
    'PRODUCT_CATALOG',
    'PRD-001',
    '招牌主打 · 秘制雪花炭烤牛小排事实',
    'GRADE_A',
    '【商品/菜品真实售价事实】
- 商品名称：秘制雪花炭烤牛小排 (SKU-BBQ-001)
- 品类：招牌牛肉现切系列
- 统一门市标价：¥88.00 / 份
- 高新万达店专属特惠价：¥68.00 / 份 (限时享 77折特惠)
- 卖点提炼与口播钩子：精选谷饲雪花牛小排，现切现烤滋滋冒油，外焦里嫩爆汁浓郁！',
    '{"sku": "SKU-BBQ-001", "standardPrice": 88.00, "storePrice": 68.00, "discountPct": 23}'::jsonb,
    1,
    NULL
),
(
    'tenant_default',
    1,
    'AUDIENCE_PROFILE',
    'AUD-001',
    '核心受众画像 · 同城情侣与闺蜜聚餐心理事实',
    'GRADE_A',
    '【目标受众决策心理事实】
- 人群标签：同城年轻情侣、闺蜜周末品质聚餐 (20-35岁都市青年)
- 核心消费痛点：同城普通烤肉肉质柴且不新鲜、用餐环境嘈杂油烟大破坏约会体验。
- 核心购买动机：原切品质牛肉肉质鲜嫩肉眼可见、排烟吸风设备高级不留异味、拍照出片氛围感佳。
- 决策顾虑点：周末用餐高峰期是否需要排队等位、性价比与人均消费。
- 推荐片尾行动号召 (CTA)：点击左下角一键预约高新万达店情侣景观位，免排队再送主厨手熬鲜果柠檬茶！',
    '{"targetAge": "20-35", "scene": "周末约会/闺蜜小聚"}'::jsonb,
    1,
    NULL
),
(
    'tenant_default',
    1,
    'CAMPAIGN_OFFER',
    'CMP-202611-01',
    '当前生效营销活动 · 周末双人欢聚立减40时效事实',
    'GRADE_A',
    '【限时营销活动与优惠时效事实 (AI安全守卫已通过)】
- 活动编号：CMP-202611-01
- 活动主题：炭火慢烤鲜肉季 · 周末双人欢聚立减40
- 优惠细则：到店消费满200元立减40元，附赠主厨手熬鲜果柠檬茶2杯，仅限高新万达旗舰店堂食使用。
- 适用门店：高新万达旗舰店
- 有效期起止：2026-11-03 至 2026-12-04 (当前处于生效期内，剩余配额 142 份)
- 时效安全守卫状态：VALID (大模型可安全引用，绝无价格幻觉)',
    '{"campaignCode": "CMP-202611-01", "offerType": "FULL_REDUCTION", "discount": 40}'::jsonb,
    1,
    '2026-12-04 23:59:59+08'
);
