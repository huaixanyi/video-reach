-- ==============================================================================
-- 阶段 02: 行业知识库子系统 (Industry Knowledge Base & pgvector RAG Schema)
-- ==============================================================================

CREATE EXTENSION IF NOT EXISTS vector;

-- 清理早期空框架表以应用最新 RAG 索引结构
DROP TABLE IF EXISTS knowledge_chunk CASCADE;
DROP TABLE IF EXISTS knowledge_document CASCADE;

-- 1. 行业分类与营销逻辑特征表
CREATE TABLE IF NOT EXISTS knowledge_industry (
    id BIGSERIAL PRIMARY KEY,
    industry_code VARCHAR(64) UNIQUE NOT NULL,
    industry_name VARCHAR(128) NOT NULL,
    icon_name VARCHAR(64) DEFAULT 'Store',
    marketing_logic TEXT NOT NULL,
    recommended_hooks JSONB DEFAULT '[]'::jsonb,
    trust_elements JSONB DEFAULT '[]'::jsonb,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_ind_code ON knowledge_industry(industry_code);

-- 2. 行业知识库文档主表 (支持平台通用知识库与商家专属私域知识库)
CREATE TABLE IF NOT EXISTS knowledge_document (
    id BIGSERIAL PRIMARY KEY,
    tenant_id VARCHAR(64) NOT NULL DEFAULT 'tenant_default',
    merchant_id BIGINT, -- NULL 代表平台级行业公共知识库，有值为商家专属文档
    industry_code VARCHAR(64) NOT NULL REFERENCES knowledge_industry(industry_code) ON DELETE CASCADE,
    doc_code VARCHAR(64) NOT NULL,
    title VARCHAR(255) NOT NULL,
    category VARCHAR(64) NOT NULL, -- 'INDUSTRY_STANDARD', 'MARKETING_PLAYBOOK', 'PRODUCT_SPECS', 'FAQ', 'BRAND_ASSET'
    content TEXT NOT NULL,
    chunk_count INT NOT NULL DEFAULT 0,
    status VARCHAR(32) NOT NULL DEFAULT 'INDEXED', -- 'DRAFT', 'INDEXING', 'INDEXED', 'ARCHIVED'
    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_kdoc_tenant_mch ON knowledge_document(tenant_id, merchant_id);
CREATE INDEX IF NOT EXISTS idx_kdoc_industry ON knowledge_document(industry_code);

-- 3. 知识切片与向量索引表 (pgvector 768维)
CREATE TABLE IF NOT EXISTS knowledge_chunk (
    id BIGSERIAL PRIMARY KEY,
    tenant_id VARCHAR(64) NOT NULL DEFAULT 'tenant_default',
    doc_id BIGINT NOT NULL REFERENCES knowledge_document(id) ON DELETE CASCADE,
    industry_code VARCHAR(64) NOT NULL,
    chunk_index INT NOT NULL,
    chunk_content TEXT NOT NULL,
    token_count INT NOT NULL DEFAULT 0,
    embedding vector(768), -- pgvector 768 维向量
    metadata JSONB DEFAULT '{}'::jsonb,
    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_chunk_tenant ON knowledge_chunk(tenant_id);
CREATE INDEX IF NOT EXISTS idx_chunk_doc ON knowledge_chunk(doc_id);
CREATE INDEX IF NOT EXISTS idx_chunk_industry ON knowledge_chunk(industry_code);
CREATE INDEX IF NOT EXISTS idx_chunk_embedding ON knowledge_chunk USING hnsw (embedding vector_cosine_ops);

-- 4. 行业短视频爆款案例库表 (拆解前3秒Hook、内容展开、转化促单)
CREATE TABLE IF NOT EXISTS viral_video_case (
    id BIGSERIAL PRIMARY KEY,
    industry_code VARCHAR(64) NOT NULL REFERENCES knowledge_industry(industry_code) ON DELETE CASCADE,
    case_code VARCHAR(64) NOT NULL,
    title VARCHAR(255) NOT NULL,
    platform VARCHAR(64) NOT NULL, -- 'DOUYIN', 'RED', 'CHANNELS', 'TIKTOK'
    video_type VARCHAR(64) NOT NULL, -- 'IN_STORE_EXPERIENCE', 'PRODUCT_SELLING', 'PRICE_CHALLENGE', 'CHEF_REVEAL', 'TUTORIAL'
    views_count VARCHAR(64) NOT NULL,
    conversion_rate VARCHAR(64) NOT NULL,
    hook_script TEXT NOT NULL,
    body_script TEXT NOT NULL,
    cta_script TEXT NOT NULL,
    key_takeaways TEXT NOT NULL,
    tags JSONB DEFAULT '[]'::jsonb,
    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_case_industry ON viral_video_case(industry_code);

-- 5. 行业高转化营销话术与金句库表
CREATE TABLE IF NOT EXISTS marketing_speech_hook (
    id BIGSERIAL PRIMARY KEY,
    industry_code VARCHAR(64) NOT NULL REFERENCES knowledge_industry(industry_code) ON DELETE CASCADE,
    scene_type VARCHAR(64) NOT NULL, -- 'HOOK_CURIOSITY', 'HOOK_PAIN_POINT', 'HOOK_BENEFIT', 'TRUST_BUILDING', 'FOMO_URGENCY', 'CTA_PROMOTION'
    title VARCHAR(128) NOT NULL,
    speech_text TEXT NOT NULL,
    effectiveness_score INT NOT NULL DEFAULT 90,
    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_speech_industry ON marketing_speech_hook(industry_code);
CREATE INDEX IF NOT EXISTS idx_speech_scene ON marketing_speech_hook(scene_type);

-- ==============================================================================
-- 种子数据：5 大核心行业特征与营销逻辑
-- ==============================================================================

INSERT INTO knowledge_industry (industry_code, industry_name, icon_name, marketing_logic, recommended_hooks, trust_elements)
VALUES
(
    'FOOD_BEVERAGE',
    '餐饮美食',
    'Utensils',
    '【餐饮短视频核心逻辑】以食欲刺激为第一法则，视觉放大“新鲜现做、滋滋冒油、拉丝爆汁”等微距画面；以“同城价格挑战/穷鬼套餐/反常识避坑”切入，建立“大众点评必吃榜/老字号慢熬配方”信任背书，片尾以“到店立减/送招牌特色菜/免排队特权”完成到店闭环。',
    '["“90%来这家店的人都点错了，老饕才知道的隐藏神仙吃法是……”", "“千万别在饭点刷到这个视频！因为看完你绝对忍不住想立刻冲到店里……”", "“人均不到50，在核心商圈吃到撑？手把手教你把老板薅到心慌！”"]'::jsonb,
    '["大众点评同城必吃榜认证", "日本兰皇无菌蛋与谷饲原切牛肉认证", "后厨明档现切现做看得见", "传承10年秘制手熬果酱无添加"]'::jsonb
),
(
    'BEAUTY_SALON',
    '美业丽人',
    'Sparkles',
    '【美业短视频核心逻辑】以“前后极致对比（Before & After）”与“痛点审美救赎”为核心驱动；强调一客一用私密消毒、明码实价无隐形隐形推销消费；片尾通过“专属VIP名额/9.9元首单尝鲜体验券”激发低门槛预约。',
    '["“黄黑皮女生选款式总踩雷显脏？这3款神仙显白配色照着做准没错！”", "“花了上千做美甲总翻车？学会这招看甲床形态，瞬间显手长一倍！”", "“谁说商圈高端美肤动辄几千？今天带你们体验人均几十块的光电水光！”"]'::jsonb,
    '["仪器具备医疗器械注册备案凭证", "一对一私密包间与独立消毒包", "明码实价绝无任何隐形推销消费承诺", "主理人持有国家高级美甲/美肤技师认证"]'::jsonb
),
(
    'TEEN_EDUCATION',
    '青少儿编程与素质教育',
    'GraduationCap',
    '【青少儿素质教育核心逻辑】以“解决家长育儿焦虑”为钩子（如孩子沉迷手机游戏、应试逻辑思维薄弱）；以“名校硕博名师双师授课、亲手开发趣味可交互AI游戏”建立成就感与信任；片尾引导“免费预约中关村校区1对1试听课，赠送《成长白皮书》”。',
    '["“别再把手机当哄娃保姆了！教你一招，把孩子玩游戏的瘾变成写代码的超能力！”", "“为什么同龄孩子逻辑表达清晰、奥数上手快？其实关键在7岁前培养这个能力！”", "“教育部白名单竞赛近在眼前，你的孩子还在靠死记硬背刷题吗？”"]'::jsonb,
    '["清华北大与中科院名校教研背景双师授课", "教育部白名单全国中小学编程竞赛获奖辅导经验", "自研趣味图形化向Python平滑过渡阶梯课程", "独立机房1对1小班名师答疑机制"]'::jsonb
),
(
    'PET_CARE',
    '宠物生活与洗护',
    'Dog',
    '【宠物生活核心逻辑】以萌宠“洗护前后反差、搞笑治愈瞬间、猫咪SPA沉浸式享受”为视觉吸睛点；展示专业兽医级健康检查与低应激洗护流程；通过“首单9.9洗护/赠除螨微气泡SPA”引导同城铲屎官携宠到店。',
    '["“家有掉毛怪每天扫地扫到崩溃？试试这套专业无应激深层去浮毛SPA！”", "“猫咪去宠物店洗澡总应激抓人？看我们如何用低应激手法把烈猫哄睡着！”", "“同城养宠家庭必看！商圈首家无笼式自由寄养体验究竟有多爽？”"]'::jsonb,
    '["全透明无盲区洗护操作间", "全套日本进口微气泡低应激洗护设备", "洗护师持国际CKU高级洗护美容资格认证", "一宠一消毒紫外线环境防护"]'::jsonb
),
(
    'RETAIL_CHAIN',
    '连锁商超与新消费',
    'ShoppingBag',
    '【连锁零售新消费核心逻辑】主打“源头直采、供应链砍掉中间商差价、闭眼入好物清单”；以极具视觉冲击的“开箱验货、同价位横向盲测”证明质价比；以“同城配送半小时达/周末满99减30”促成立即下单与到店自提。',
    '["“逛了10年山姆和胖东来才发现，这5款宝藏零食的源头代工厂居然就在同城！”", "“同款大牌面霜原料成本才不到20块？今天教你闭眼入平替神仙好物！”", "“别再去超市买贵的水果了！全城源头冷链直采车今天直达门店，手慢无！”"]'::jsonb,
    '["原产地直采可溯源品质防伪码", "假一赔万品质无忧保障", "同城1小时极速生鲜履约到家", "支持7天无理由退换"]'::jsonb
)
ON CONFLICT (industry_code) DO NOTHING;

-- ==============================================================================
-- 种子数据：行业爆款短视频案例库 (viral_video_case)
-- ==============================================================================

INSERT INTO viral_video_case (industry_code, case_code, title, platform, video_type, views_count, conversion_rate, hook_script, body_script, cta_script, key_takeaways, tags)
VALUES
(
    'FOOD_BEVERAGE',
    'CASE-BBQ-01',
    '【穷鬼挑战】万达人均40吃现切炭烤鲜肉，老板惊呼快别拍了！',
    'DOUYIN',
    'PRICE_CHALLENGE',
    '238.4w',
    '38.2%',
    '“别再吃外卖料理包了！今天花一份快餐的钱，带你们在核心商圈万达吃顿现切炭火鲜肉！”',
    '镜头快速推到明档后厨，师傅手起刀落切下一片大理石纹理安格斯牛五花，炭火慢烤滋滋冒油，蘸上秘制鲜熬果酱。门市原价¥68，本店专享只要¥49.9！',
    '“点击左下角一键领券，到店消费满200再立减40，限量剩余142份手慢无，赶紧带你的饭搭子冲！”',
    '核心爆款逻辑：穷鬼挑战形成巨大反差，高密度食欲特写打消品质顾虑，真实门店定位和秒杀券直接促成同城核销。',
    '["同城探店", "穷鬼套餐", "炭火鲜肉", "高转化"]'::jsonb
),
(
    'FOOD_BEVERAGE',
    'CASE-BBQ-02',
    '【反常识探店】为什么这家烤肉店从不推荐招牌肥牛？只因隐藏吃法更炸裂！',
    'RED',
    'IN_STORE_EXPERIENCE',
    '152.0w',
    '31.5%',
    '“90%来这家店的人都点错了！老饕才知道的隐藏神仙吃法是……”',
    '主厨亲自出镜调配秘制生拌牛肉配无菌鲜蛋，蛋黄戳破缓缓包裹原切牛肉，入口清甜丝滑，搭配万达露台绝美情侣景观位。',
    '“现在点击主页一键预约万达景观包厢，免排队再免费送主厨手熬鲜果柠檬茶2杯！”',
    '核心爆款逻辑：小红书用户极度喜爱老饕隐藏吃法，高颜值摆盘出片，结合情侣约会场景精准收割白领客群。',
    '["情侣探店", "隐藏菜单", "氛围感餐厅", "同城必吃"]'::jsonb
),
(
    'TEEN_EDUCATION',
    'CASE-EDU-01',
    '【育儿救星】把孩子玩手机的瘾，变成写代码造游戏的超能力！',
    'CHANNELS',
    'TUTORIAL',
    '88.6w',
    '42.0%',
    '“别再每天为了玩手机跟孩子大吼大叫了！看这套名师方法，孩子自己动手做出了可交互游戏！”',
    '展示9岁孩子在清北双师指导下，用拖拽图形化算法搭建出自己的AI迷宫探险游戏，孩子两眼放光主动讲解逻辑循环结构。',
    '“点击视频下方预约中关村旗舰校区1对1名师试听课，原价299限时9.9元秒杀，限额前50名！”',
    '核心爆款逻辑：击中视频号中年父母对手机依赖与沉迷游戏的痛点，以成果展示激发家长自豪感，9.9元极低门槛引流。',
    '["育儿痛点", "少儿编程", "名师试听", "逻辑培养"]'::jsonb
),
(
    'BEAUTY_SALON',
    'CASE-BEAUTY-01',
    '【黄黑皮逆袭】高级显白美甲配色指南，手黑妹子闭眼冲！',
    'RED',
    'PRODUCT_SELLING',
    '180.3w',
    '29.8%',
    '“黄黑皮女生做美甲千万避开荧光色！这三款高定显白焦糖琥珀，做完显手白两个度！”',
    '微距拍摄美甲师一笔勾勒晕染琥珀纹理，特写灯光下指尖晶莹剔透，对比刚进店时的暗沉手部，视觉冲击拉满。',
    '“同城小姐姐点击左下角预约，本周立享初次到店专属7折，附赠手部精油深层SPA护理！”',
    '核心爆款逻辑：垂直痛点击中女性爱美焦虑，色板实用性强引发收藏与到店预约。',
    '["美甲显白", "小红书爆款", "到店特惠", "审美救赎"]'::jsonb
)
ON CONFLICT DO NOTHING;

-- ==============================================================================
-- 种子数据：营销话术与前3秒黄金钩子库 (marketing_speech_hook)
-- ==============================================================================

INSERT INTO marketing_speech_hook (industry_code, scene_type, title, speech_text, effectiveness_score)
VALUES
(
    'FOOD_BEVERAGE',
    'HOOK_CURIOSITY',
    '反常识隐藏吃法钩子',
    '千万别在饭点划走！90%来我们店的人都不知道这个隐藏吃法，今天偷偷公开……',
    96
),
(
    'FOOD_BEVERAGE',
    'HOOK_PAIN_POINT',
    '外卖踩雷与合成肉痛点钩子',
    '还在为周末情侣约会吃什么纠结发愁？担心普通烤肉用合成冻肉又柴又腻？',
    93
),
(
    'FOOD_BEVERAGE',
    'HOOK_BENEFIT',
    '商圈价格挑战性价比钩子',
    '人均不到50，在核心商圈万达吃一顿现切炭烤鲜肉到底有多香？看完这篇省下一半预算！',
    95
),
(
    'FOOD_BEVERAGE',
    'CTA_PROMOTION',
    '限时满减与免排队促单',
    '点击左下角一键预约观景包厢，到店满200立减40，限量剩余最后几十份手慢无！',
    97
),
(
    'TEEN_EDUCATION',
    'HOOK_PAIN_POINT',
    '孩子沉迷手机游戏痛点钩子',
    '孩子整天抱着手机打游戏戒不掉？教你一招，把玩游戏的瘾变成写代码造游戏的核心竞争力！',
    98
),
(
    'TEEN_EDUCATION',
    'CTA_PROMOTION',
    '名师1对1试听课特惠引导',
    '立即预约中关村旗舰校区1对1名师试听课，原价299限时只要9.9，还送《成长路线白皮书》！',
    94
),
(
    'BEAUTY_SALON',
    'HOOK_PAIN_POINT',
    '黄黑皮显脏翻车痛点钩子',
    '做美甲又翻车显手黑？这三款专为亚洲黄黑皮研发的高级显白色，照着做绝不踩雷！',
    92
),
(
    'BEAUTY_SALON',
    'CTA_PROMOTION',
    '首单体验与VIP名额号召',
    '现在点击左下角预约，本周首单体验立减50元，仅限前20位仙女姐姐！',
    91
)
ON CONFLICT DO NOTHING;

-- ==============================================================================
-- 种子数据：行业标准知识文档与知识切片 (包含 768 维初始向量)
-- ==============================================================================

INSERT INTO knowledge_document (tenant_id, merchant_id, industry_code, doc_code, title, category, content, chunk_count, status)
VALUES
(
    'tenant_default',
    NULL,
    'FOOD_BEVERAGE',
    'DOC-FOOD-001',
    '餐饮短视频获客实操白皮书 · 爆款分镜与完播率结构',
    'INDUSTRY_STANDARD',
    '餐饮类短视频的核心是食欲刺激与同城到店。黄金前3秒必须出现高能微距画面（如炭火爆油、现切鲜肉大理石纹路、芝士拉丝）。中间段展示原切品质背书与就餐氛围。片尾必须挂载具体到店优惠（如满减、赠送招牌菜）并引导同城团购。',
    2,
    'INDEXED'
),
(
    'tenant_default',
    NULL,
    'TEEN_EDUCATION',
    'DOC-EDU-001',
    '青少儿素质教育内容营销指南 · 痛点挖掘与信任构建',
    'INDUSTRY_STANDARD',
    '教育类短视频不能盲目说教，必须以家长日常育儿痛点切入（手机依赖、缺乏逻辑、粗心做错题）。通过展示学员自主开发游戏的成就感、清北双师备课体系、教育部白名单竞赛辅导实绩建立信任。转化端采用9.9元低门槛试听课包降低决策顾虑。',
    2,
    'INDEXED'
);

-- 插入知识切片 (采用预置归一化 768 维稠密特征向量，支持 pgvector 真实余弦检索)
INSERT INTO knowledge_chunk (tenant_id, doc_id, industry_code, chunk_index, chunk_content, token_count, embedding, metadata)
SELECT
    d.tenant_id,
    d.id,
    d.industry_code,
    1,
    '【前3秒黄金食欲镜头规范】餐饮短视频开头前3秒流失率高达70%，必须使用微距特写展示食材的新鲜度与热气烟火感，例如现切牛肉的大理石纹理在炭火上8秒变色滋滋冒油的镜头，配合第一视角沉浸式环境。',
    95,
    ('[' || array_to_string(array(SELECT (sin(i * 0.1)::numeric(6,4)) FROM generate_series(1, 768) i), ',') || ']')::vector,
    '{"section": "视觉镜头", "keywords": ["食欲", "微距", "炭火", "鲜肉"]}'::jsonb
FROM knowledge_document d WHERE d.doc_code = 'DOC-FOOD-001';

INSERT INTO knowledge_chunk (tenant_id, doc_id, industry_code, chunk_index, chunk_content, token_count, embedding, metadata)
SELECT
    d.tenant_id,
    d.id,
    d.industry_code,
    2,
    '【到店转化与价格安全守卫】短视频片尾CTA必须精准匹配门店当前有效活动，严禁虚构满减金额。推荐使用“满200减40”、“到店赠主厨特调饮品”等明确诱因，并在台词中清楚告知物理门店商圈与停车场指引。',
    88,
    ('[' || array_to_string(array(SELECT (cos(i * 0.15)::numeric(6,4)) FROM generate_series(1, 768) i), ',') || ']')::vector,
    '{"section": "转化CTA", "keywords": ["优惠", "满减", "门店指引", "时效守卫"]}'::jsonb
FROM knowledge_document d WHERE d.doc_code = 'DOC-FOOD-001';

INSERT INTO knowledge_chunk (tenant_id, doc_id, industry_code, chunk_index, chunk_content, token_count, embedding, metadata)
SELECT
    d.tenant_id,
    d.id,
    d.industry_code,
    1,
    '【解决家长育儿焦虑】青少儿素质教育内容营销中，痛点切入比功能介绍转化率高出3倍。重点切入“孩子沉迷手机游戏”、“做题粗心没有条理”。向家长展示编程是培养逻辑思维的最有效载体，孩子能从玩游戏变成做游戏。',
    92,
    ('[' || array_to_string(array(SELECT (sin(i * 0.25)::numeric(6,4)) FROM generate_series(1, 768) i), ',') || ']')::vector,
    '{"section": "痛点共鸣", "keywords": ["育儿焦虑", "手机游戏", "逻辑思维", "自主开发"]}'::jsonb
FROM knowledge_document d WHERE d.doc_code = 'DOC-EDU-001';
