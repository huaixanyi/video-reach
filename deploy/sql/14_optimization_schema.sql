-- =============================================================================
-- VideoReach AI · 10. AI 运营优化子系统（AI Optimization）Schema
-- =============================================================================

-- 1. 爆款视频特征结构提取表
CREATE TABLE IF NOT EXISTS opt_viral_pattern (
    id BIGSERIAL PRIMARY KEY,
    merchant_id BIGINT NOT NULL,
    source_video_title VARCHAR(255) NOT NULL,
    platform VARCHAR(32) NOT NULL DEFAULT 'DOUYIN',
    hook_type VARCHAR(64) NOT NULL,
    hook_title VARCHAR(255) NOT NULL,
    hook_script TEXT NOT NULL,
    retention_golden_rate NUMERIC(5, 2) NOT NULL DEFAULT 0.00,
    completion_rate NUMERIC(5, 2) NOT NULL DEFAULT 0.00,
    cpl NUMERIC(10, 2) NOT NULL DEFAULT 0.00,
    high_freq_keywords TEXT,
    bgm_style VARCHAR(64),
    cta_pattern TEXT,
    synced_to_knowledge BOOLEAN NOT NULL DEFAULT FALSE,
    knowledge_ref_id BIGINT,
    created_at TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_opt_pattern_merchant ON opt_viral_pattern(merchant_id);
CREATE INDEX IF NOT EXISTS idx_opt_pattern_type ON opt_viral_pattern(hook_type);

-- 2. 低效视频留存诊断与归因分析表
CREATE TABLE IF NOT EXISTS opt_diagnostic_report (
    id BIGSERIAL PRIMARY KEY,
    merchant_id BIGINT NOT NULL,
    video_id BIGINT,
    video_title VARCHAR(255) NOT NULL,
    platform VARCHAR(32) NOT NULL DEFAULT 'DOUYIN',
    dropoff_point_sec INT NOT NULL DEFAULT 3,
    retention_5s_rate NUMERIC(5, 2) NOT NULL DEFAULT 0.00,
    completion_rate NUMERIC(5, 2) NOT NULL DEFAULT 0.00,
    diagnostic_type VARCHAR(64) NOT NULL,
    issue_description TEXT NOT NULL,
    optimization_suggestion TEXT NOT NULL,
    rewritten_hook TEXT,
    status VARCHAR(32) NOT NULL DEFAULT 'PENDING',
    created_at TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_opt_diag_merchant ON opt_diagnostic_report(merchant_id);
CREATE INDEX IF NOT EXISTS idx_opt_diag_status ON opt_diagnostic_report(status);

-- 3. 下一周同城短视频内容策略 Agent 建议表
CREATE TABLE IF NOT EXISTS opt_strategy_recommendation (
    id BIGSERIAL PRIMARY KEY,
    merchant_id BIGINT NOT NULL,
    recommend_week VARCHAR(32) NOT NULL DEFAULT '2026-W45',
    platform VARCHAR(32) NOT NULL DEFAULT 'DOUYIN',
    strategy_type VARCHAR(64) NOT NULL,
    topic_title VARCHAR(255) NOT NULL,
    recommended_hook TEXT NOT NULL,
    shooting_guide TEXT NOT NULL,
    target_audience VARCHAR(128),
    expected_cpl NUMERIC(10, 2) NOT NULL DEFAULT 0.00,
    expected_views VARCHAR(64) NOT NULL DEFAULT '5.0w - 8.0w',
    accepted BOOLEAN NOT NULL DEFAULT FALSE,
    associated_topic_id BIGINT,
    created_at TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_opt_strat_merchant ON opt_strategy_recommendation(merchant_id);
CREATE INDEX IF NOT EXISTS idx_opt_strat_accepted ON opt_strategy_recommendation(accepted);

-- 4. 智能复盘周报 / 月报表
CREATE TABLE IF NOT EXISTS opt_review_report (
    id BIGSERIAL PRIMARY KEY,
    merchant_id BIGINT NOT NULL,
    report_type VARCHAR(32) NOT NULL DEFAULT 'WEEKLY',
    report_title VARCHAR(255) NOT NULL,
    cycle_start DATE NOT NULL,
    cycle_end DATE NOT NULL,
    total_views BIGINT NOT NULL DEFAULT 0,
    total_leads INT NOT NULL DEFAULT 0,
    total_store_visits INT NOT NULL DEFAULT 0,
    total_gmv NUMERIC(12, 2) NOT NULL DEFAULT 0.00,
    avg_cpl NUMERIC(10, 2) NOT NULL DEFAULT 0.00,
    overall_roi NUMERIC(5, 2) NOT NULL DEFAULT 0.00,
    key_achievements TEXT NOT NULL,
    bottleneck_analysis TEXT NOT NULL,
    next_step_actions TEXT NOT NULL,
    created_at TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_opt_review_merchant ON opt_review_report(merchant_id);

-- =============================================================================
-- 初始化基准运营优化与诊断数据 (Merchant ID = 1)
-- =============================================================================

INSERT INTO opt_viral_pattern (merchant_id, source_video_title, platform, hook_type, hook_title, hook_script, retention_golden_rate, completion_rate, cpl, high_freq_keywords, bgm_style, cta_pattern, synced_to_knowledge, knowledge_ref_id)
VALUES 
(1, '【炭火五花肉微距爆汁】人均40+吃到撑的宝藏私房烤肉！', 'DOUYIN', 'VALUE_CONTRAST', '性价比反差+微距爆汁 Hook', '在万达人均40几吃现烤黑猪五花？别不信，今天带你避开所有网红店智商税！', 78.50, 32.40, 15.60, '现切现烤, 爆汁黑猪肉, 独家秘制干碟, 万达商圈, 领券立减40', '轻快探店节奏 (Yunxi 1.15x)', '左下角定位万达店，满200减40限时券只剩最后18张，手慢无！', TRUE, 1),
(1, '【炭火慢熬牛排锅】主厨10年秘制配方首次公开', 'CHANNELS', 'PAIN_CURIOSITY', '品质秘方+好奇探索 Hook', '总有人问为什么我们家的炭火牛排能嫩到不用咬？答案就在这锅熬了4小时的牛骨原汤里！', 73.20, 29.80, 18.20, '10年老方, 纯牛骨慢熬, 鲜切战斧, 提前预约', '温暖匠心故事音效 (Yunjian 1.05x)', '点击视频左下方POI，立即领取老饕专享炭火套餐！', FALSE, NULL),
(1, '【同城排队避坑指南】周末带家人来万达怎么吃最划算？', 'DOUYIN', 'SOCIAL_PROOF', '同城榜首+家庭避坑 Hook', '连续3年霸榜高新万达烤肉好评榜！带爸妈孩子聚餐不想踩雷，看这一条就够了！', 81.60, 34.50, 14.80, '好评榜首, 纯炭火无烟, 独立包厢, 免费停车, 4人超值套餐', '温馨家庭探店旋律 (Xiaoxiao 1.10x)', '提前在主页私信预订包间，到店直接免排队再送炭火口蘑一份！', TRUE, 2);

INSERT INTO opt_diagnostic_report (merchant_id, video_id, video_title, platform, dropoff_point_sec, retention_5s_rate, completion_rate, diagnostic_type, issue_description, optimization_suggestion, rewritten_hook, status)
VALUES
(1, 101, '【老式冷面新吃法】夏日解腻神器来了', 'DOUYIN', 4, 18.40, 6.80, 'AUDIO_DELAY', '前3.2秒纯静音长镜头展示门头，缺乏核心痛点切入与抓耳第一句话，导致开篇5秒观众流失率超过 81.6%！', '删除门头空镜头，开篇直接展示大碗碎冰冷面特写+酸甜吸溜声，配合Yunxi快节奏口播‘天热没胃口？这一大碗冰爽冷面直接封神！’', '35度大热天不想吃油腻？高新万达这家藏了3年的冰爽大冷面，第一口直接封神！', 'PENDING'),
(1, 102, '【团购优惠说明】本店近期优惠活动介绍', 'DOUYIN', 14, 34.20, 8.50, 'CTA_MISSING', '前段食材展示良好，但视频后半段平铺直叙，未说明具体到手价多少、领券入口在何处，导致线索转化率跌至 0.4%！', '明确标出到手价‘立省40元’，片尾强制加入强指引箭头指向左下方POI，制造倒计时库存紧迫感。', '别再去店里按原价买单了！今天这条视频挂的40元特惠券，仅限万达店前50名！', 'PENDING'),
(1, 103, '【炭火工艺介绍】优质果木炭的选用标准', 'KUAISHOU', 5, 22.00, 9.10, 'HOOK_WEAK', '开篇讲解木炭树种，属于典型B端专业视角的‘自嗨内容’，顾客无法在3秒内感知与其用餐体验的直接利益关联。', '将‘选用果木炭’转化为顾客可感知的‘烤肉不呛眼睛、肉质自带果木清香’痛点反差对比。', '为什么别人家吃烤肉满身烟味，我们家吃完身上居然还有淡淡果香？秘密全在炭里！', 'APPLIED');

INSERT INTO opt_strategy_recommendation (merchant_id, recommend_week, platform, strategy_type, topic_title, recommended_hook, shooting_guide, target_audience, expected_cpl, expected_views, accepted, associated_topic_id)
VALUES
(1, '下周 (11.09-11.15)', 'DOUYIN', 'CAMPAIGN_PROMO', '【万达立冬进补季】满200立减40！炭火现切安格斯牛排双人抢鲜套餐', '立冬降温吃什么？带上身边最能吃肉的TA，这一大盘炭火安格斯牛排直接安排！', '微距景别抓拍牛排在红彤炭火上滋滋滋冒油声（前2秒），快速切主厨刀切爆汁切面，右上角加满200减40角标', '高新万达周边3-5公里上班族、情侣约会、周末品质聚餐人群', 16.50, '6.5w - 9.0w', FALSE, NULL),
(1, '下周 (11.09-11.15)', 'XIAOHONGSHU', 'STORE_IMMERSION', '【万达隐藏吃法】烤肉店里居然能自制爆浆芝士牛五花饭？', '在万达吃烤肉别傻傻干吃了！跟着小红书姐妹这样调，直接封神！', '第一人称俯拍DIY拌饭过程，拉丝芝士特写慢动作，暖色调滤镜，背景音乐选用轻快Lo-Fi', '年轻女性、大学生、美食打卡猎奇人群', 19.80, '3.5w - 5.5w', FALSE, NULL),
(1, '下周 (11.09-11.15)', 'CHANNELS', 'PAIN_SOLUTION', '【家庭聚餐首选】纯炭火无烟独立大包厢，带长辈孩子绝不踩雷', '周末一大家子出门聚餐最头疼环境嘈杂？来万达这家私密包厢，长辈都夸你会选！', '推镜头展示大包间无烟排风系统，全家其乐融融围炉镜头，主厨呈递新鲜切肉', '30-50岁家庭中坚力量、亲友聚会、商务轻宴请', 21.00, '2.8w - 4.5w', TRUE, 12);

INSERT INTO opt_review_report (merchant_id, report_type, report_title, cycle_start, cycle_end, total_views, total_leads, total_store_visits, total_gmv, avg_cpl, overall_roi, key_achievements, bottleneck_analysis, next_step_actions)
VALUES
(1, 'WEEKLY', '2026年第44周短视频获客全链路复盘周报', '2026-10-27', '2026-11-02', 287168, 1280, 1890, 288400.00, 18.80, 4.63,
'1. 抖音爆款《炭火五花肉微距爆汁》单条拉动曝光 18.4 万次，完播率高达 32.4%，贡献 68% 咨询线索；\n2. 满200减40优惠券到店核销率达 58.33%，创单周核销新高；\n3. 综合获客成本 (CPL) 稳定在 ¥18.8，较传统竞价获客成本降低 62.4%。',
'1. 冷面与木炭工艺类视频因前3秒缺乏视觉冲击与出声延迟，完播率低于 8%，产生无效投放消耗；\n2. 小红书平台互动率高但到店转化率偏低，主因在于缺乏清晰的‘主页私信领券’转化闭环 CTA；\n3. 周末晚高峰（18:00-20:00）到店客流溢出，但工作日中午（11:30-13:30）座位利用率仍有 35% 提升空间。',
'1. 下周内容策略重仓‘立冬滋补’与‘工作日双人特惠商务餐’，削减低效说教科普视频；\n2. 针对小红书渠道全面升级‘置顶笔记+私信自动发放15元尝鲜券’转化机制；\n3. 启动前3秒痛点黄金公式库反哺，将五花肉微距爆汁分镜结构注入行业知识库 RAG 索引。');
