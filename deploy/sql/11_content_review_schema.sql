-- =========================================================================
-- VideoReach AI - 07. 视频内容审核子系统 Schema (PostgreSQL 16)
-- 包含：商业事实核对、广告法极限词拦截、AI生成标识存证与人工三审工单
-- =========================================================================

CREATE TABLE IF NOT EXISTS rv_review_order (
    id VARCHAR(64) PRIMARY KEY,
    tenant_id VARCHAR(64) NOT NULL DEFAULT 'tenant_default',
    merchant_id BIGINT NOT NULL DEFAULT 1,
    store_id BIGINT DEFAULT 1,
    project_id VARCHAR(64) NOT NULL,
    title VARCHAR(255) NOT NULL,
    video_url TEXT NOT NULL,
    cover_url TEXT,
    duration DOUBLE PRECISION DEFAULT 28.5,
    voiceover_text TEXT,
    
    -- 第一层：AI 文本事实核对 (核验台词中的价格、折扣、满减与 Grade A 经营事实)
    fact_check_status VARCHAR(32) NOT NULL DEFAULT 'PASSED', -- PASSED, WARNING, FAILED
    fact_check_score INT NOT NULL DEFAULT 100,
    fact_check_details TEXT DEFAULT '{"priceCheck":"PASSED","productCheck":"PASSED","campaignCheck":"PASSED","storeCheck":"PASSED"}',
    
    -- 第二层：合规与极限词机审 (广告法极限词拦截、违禁词检测)
    compliance_status VARCHAR(32) NOT NULL DEFAULT 'PASSED', -- PASSED, VIOLATION
    violation_words TEXT DEFAULT '[]',
    sensitive_level VARCHAR(16) NOT NULL DEFAULT 'LOW', -- LOW, MEDIUM, HIGH
    
    -- 第三层：AI 生成标识与人工终审
    ai_label_applied BOOLEAN NOT NULL DEFAULT TRUE, -- 是否自动打上“AI辅助生成 / 宣传示意”标识
    review_status VARCHAR(32) NOT NULL DEFAULT 'PENDING_REVIEW', -- PENDING_REVIEW, APPROVED, REJECTED, RE_EDIT
    reviewer_id VARCHAR(64),
    reviewer_name VARCHAR(64),
    review_comment TEXT,
    reviewed_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_rv_order_tenant_merchant ON rv_review_order (tenant_id, merchant_id);
CREATE INDEX IF NOT EXISTS idx_rv_order_status ON rv_review_order (review_status);
CREATE INDEX IF NOT EXISTS idx_rv_order_project ON rv_review_order (project_id);

CREATE TABLE IF NOT EXISTS rv_audit_log (
    id BIGSERIAL PRIMARY KEY,
    review_order_id VARCHAR(64) NOT NULL,
    operator_id VARCHAR(64),
    operator_name VARCHAR(64),
    action VARCHAR(64) NOT NULL, -- SUBMIT, AI_AUTO_CHECK, MANUAL_APPROVE, MANUAL_REJECT, RE_EDIT
    remark TEXT,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_rv_audit_order ON rv_audit_log (review_order_id);

CREATE TABLE IF NOT EXISTS rv_compliance_rule (
    id VARCHAR(64) PRIMARY KEY,
    rule_type VARCHAR(64) NOT NULL, -- AD_LAW_EXTREME, MEDICAL_CLAIM, PRICE_CONSISTENCY
    keyword VARCHAR(64) NOT NULL,
    severity VARCHAR(16) NOT NULL DEFAULT 'CRITICAL', -- CRITICAL, WARNING, SUGGESTION
    replacement_suggestion VARCHAR(128),
    description VARCHAR(255)
);

-- =========================================================================
-- 种子数据初始化：广告法极限词与合规规则词典
-- =========================================================================

INSERT INTO rv_compliance_rule (id, rule_type, keyword, severity, replacement_suggestion, description)
VALUES
('RULE-01', 'AD_LAW_EXTREME', '第一', 'CRITICAL', '老饕首选 / 口碑之选', '新广告法明确禁止使用绝对化极限词“第一”'),
('RULE-02', 'AD_LAW_EXTREME', '全网最低', 'CRITICAL', '门店专享特惠 / 钜惠福利', '涉嫌价格绝对化，无充分全网同类凭证易被市场监管处罚'),
('RULE-03', 'AD_LAW_EXTREME', '绝无仅有', 'CRITICAL', '独家配方 / 匠心手作', '绝对化极限宣传词违规'),
('RULE-04', 'AD_LAW_EXTREME', '顶级', 'CRITICAL', '品质上乘 / 精选优质', '禁止使用最高级修饰'),
('RULE-05', 'AD_LAW_EXTREME', '百分之百', 'WARNING', '严谨现切 / 标准克重', '绝对化定量用语风险'),
('RULE-06', 'MEDICAL_CLAIM', '药到病除', 'CRITICAL', '美味开胃 / 滋补暖胃', '普通餐饮食品严禁宣传药用或医疗功效'),
('RULE-07', 'PRICE_CONSISTENCY', '免费赠送', 'WARNING', '到店参与活动即领 / 随单赠送', '需明确附带条件，避免误导消费者虚假宣传')
ON CONFLICT (id) DO NOTHING;

-- 预置 3 个代表性审核工单
INSERT INTO rv_review_order (
    id, tenant_id, merchant_id, store_id, project_id, title,
    video_url, cover_url, duration, voiceover_text,
    fact_check_status, fact_check_score, fact_check_details,
    compliance_status, violation_words, sensitive_level,
    ai_label_applied, review_status, reviewer_id, reviewer_name,
    review_comment, reviewed_at
) VALUES
(
    'REV-20261105-001', 'tenant_default', 1, 1, 'PROJ-20261105-001',
    '【反常识探店】为什么这家炭火烤肉店从不推荐招牌肥牛？老饕吃法全公开',
    'https://images.unsplash.com/photo-1544025162-d76694265947?w=1080',
    'https://images.unsplash.com/photo-1544025162-d76694265947?w=800&auto=format&fit=crop&q=80',
    28.5,
    '90%来这家万达炭火烤肉的人都点错了！老饕才知道的隐藏神仙吃法是，现切雪花牛肉烤至双面微焦，一定要蘸后厨现熬6小时的秘制果香蘸料！点击左下角领满200减40优惠券，周末快带闺蜜来打卡！',
    'PASSED', 100,
    '{"priceVerify":"¥49.90 (门店事实完全吻合)","productVerify":"招牌雪花牛肉 (真实菜品在售)","campaignVerify":"满200立减40 (有效期至本月底)","storeVerify":"高新万达旗舰店 (POI物理门店已认证)"}',
    'PASSED', '[]', 'LOW',
    TRUE, 'APPROVED', 'USR-OPERATOR-01', '张运营主管',
    '画面制作精良，价格与活动 100% 吻合经营事实，AI 生成透明标识已贴片，准予分发至抖音/视频号！',
    CURRENT_TIMESTAMP - INTERVAL '10 minutes'
),
(
    'REV-20261105-002', 'tenant_default', 1, 1, 'PROJ-20261105-002',
    '【穷鬼套餐挑战】人均39在万达吃到撑？主厨亲传3步薅老板羊毛攻略',
    'https://images.unsplash.com/photo-1555939594-58d7cb561ad1?w=1080',
    'https://images.unsplash.com/photo-1555939594-58d7cb561ad1?w=800&auto=format&fit=crop&q=80',
    24.0,
    '别再吃外卖了！今天花一份快餐钱，在万达吃顿现切炭火烤肉！招牌牛五花烤8秒肉汁翻面，两人同行单人不到40，主厨秘方教你薅老板羊毛！',
    'PASSED', 100,
    '{"priceVerify":"人均¥39套餐 (事实库已核准)","productVerify":"现切安格斯牛五花 (真实上架)","campaignVerify":"双人同行特惠 (有效活动)","storeVerify":"高新万达旗舰店 (商圈已定位)"}',
    'PASSED', '[]', 'LOW',
    TRUE, 'PENDING_REVIEW', NULL, NULL,
    NULL, NULL
),
(
    'REV-20261105-003', 'tenant_default', 1, 1, 'PROJ-20261105-003',
    '【主厨私房揭秘】每天现熬6小时秘制蘸料配方全部公开，拌鞋底都香！',
    'https://images.unsplash.com/photo-1504674900247-0877df9cc836?w=1080',
    'https://images.unsplash.com/photo-1504674900247-0877df9cc836?w=800&auto=format&fit=crop&q=80',
    31.2,
    '老板让我把这个视频删了，但我偏要把核心配方告诉大家！每天清晨六点文火现熬6小时，独家秘制果香蘸料，拌什么都好吃！',
    'WARNING', 92,
    '{"priceVerify":"无需额外付费 (免费提供自选)","productVerify":"独家秘制果香蘸酱 (后厨工艺)","campaignVerify":"常规就餐赠送","note":"文案含‘拌鞋底都香’民间夸张语，需确认是否符合品牌形象"}',
    'PASSED', '[]', 'LOW',
    TRUE, 'PENDING_REVIEW', NULL, NULL,
    NULL, NULL
)
ON CONFLICT (id) DO NOTHING;

-- 预置审计操作日志
INSERT INTO rv_audit_log (review_order_id, operator_id, operator_name, action, remark)
VALUES
('REV-20261105-001', 'SYSTEM_AI', 'AI事实核验引擎', 'AI_AUTO_CHECK', '三层机审完成：经营事实Grade A 100%比对一致，无广告法极限违禁词'),
('REV-20261105-001', 'USR-OPERATOR-01', '张运营主管', 'MANUAL_APPROVE', '人工终审通过，准予推流发布'),
('REV-20261105-002', 'SYSTEM_AI', 'AI事实核验引擎', 'AI_AUTO_CHECK', '三层机审完成：价格与菜品真实有效，已打上宣传示意标识'),
('REV-20261105-003', 'SYSTEM_AI', 'AI事实核验引擎', 'AI_AUTO_CHECK', '三层机审完成：事实比对通过，存在1项文案民间夸张提示')
ON CONFLICT (id) DO NOTHING;
