-- ============================================================
-- VideoReach AI - 关系型数据库结构 (PostgreSQL 16)
-- 遵循 TREE.md 第六节业务边界与多租户隔离规范
-- ============================================================

-- 启用 pgvector 向量扩展
CREATE EXTENSION IF NOT EXISTS vector;

-- ------------------------------------------------------------
-- 1. 系统管理模块 (System)
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS sys_tenant (
    id VARCHAR(64) PRIMARY KEY,
    name VARCHAR(128) NOT NULL,
    plan_tier VARCHAR(32) DEFAULT 'TRIAL',
    status VARCHAR(32) DEFAULT 'ACTIVE',
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS sys_user (
    id BIGSERIAL PRIMARY KEY,
    tenant_id VARCHAR(64) NOT NULL REFERENCES sys_tenant(id),
    username VARCHAR(64) NOT NULL,
    phone VARCHAR(32) NOT NULL,
    password_hash VARCHAR(255),
    role VARCHAR(32) DEFAULT 'MERCHANT_ADMIN',
    status VARCHAR(32) DEFAULT 'ACTIVE',
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- ------------------------------------------------------------
-- 2. 商家管理模块 (Merchant)
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS merchant (
    id BIGSERIAL PRIMARY KEY,
    tenant_id VARCHAR(64) NOT NULL REFERENCES sys_tenant(id),
    merchant_code VARCHAR(64) UNIQUE,
    name VARCHAR(128) NOT NULL,
    display_name VARCHAR(128),
    brand_name VARCHAR(128) NOT NULL,
    industry_category VARCHAR(64) NOT NULL,
    industry_sub_category VARCHAR(64),
    country_code VARCHAR(8) DEFAULT 'CN',
    city VARCHAR(64),
    address VARCHAR(255),
    default_timezone VARCHAR(64) DEFAULT 'Asia/Shanghai',
    default_currency VARCHAR(8) DEFAULT 'CNY',
    default_locale VARCHAR(16) DEFAULT 'zh-CN',
    contact_name VARCHAR(64),
    contact_phone VARCHAR(32),
    contact_email VARCHAR(128),
    description TEXT,
    logo_url VARCHAR(512),
    business_license_no VARCHAR(64),
    status VARCHAR(32) DEFAULT 'ACTIVE',
    completeness_score INTEGER DEFAULT 0,
    missing_items JSONB DEFAULT '[]'::jsonb,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    is_deleted INTEGER DEFAULT 0
);

CREATE TABLE IF NOT EXISTS merchant_audit_log (
    id BIGSERIAL PRIMARY KEY,
    tenant_id VARCHAR(64) NOT NULL,
    merchant_id BIGINT NOT NULL,
    action VARCHAR(64) NOT NULL,
    field_name VARCHAR(64),
    old_value TEXT,
    new_value TEXT,
    operator_id VARCHAR(64),
    operator_name VARCHAR(64),
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);
CREATE INDEX IF NOT EXISTS idx_mch_audit_log ON merchant_audit_log(tenant_id, merchant_id);

CREATE TABLE IF NOT EXISTS brand (
    id BIGSERIAL PRIMARY KEY,
    tenant_id VARCHAR(64) NOT NULL REFERENCES sys_tenant(id),
    merchant_id BIGINT NOT NULL REFERENCES merchant(id),
    brand_code VARCHAR(64) UNIQUE NOT NULL,
    name VARCHAR(128) NOT NULL,
    slogan VARCHAR(255),
    positioning VARCHAR(255),
    brand_story TEXT,
    tone_voice VARCHAR(64) DEFAULT 'PROFESSIONAL',
    primary_color VARCHAR(32) DEFAULT '#7C3AED',
    secondary_color VARCHAR(32) DEFAULT '#4F46E5',
    logo_light_url VARCHAR(512),
    logo_dark_url VARCHAR(512),
    watermark_rule VARCHAR(128) DEFAULT 'TOP_RIGHT',
    recommended_words TEXT DEFAULT '[]',
    forbidden_words TEXT DEFAULT '[]',
    status VARCHAR(32) DEFAULT 'ACTIVE',
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    is_deleted INTEGER DEFAULT 0
);
CREATE INDEX IF NOT EXISTS idx_brand_tenant ON brand(tenant_id, merchant_id);

CREATE TABLE IF NOT EXISTS store (
    id BIGSERIAL PRIMARY KEY,
    tenant_id VARCHAR(64) NOT NULL,
    merchant_id BIGINT NOT NULL REFERENCES merchant(id),
    brand_id BIGINT REFERENCES brand(id),
    store_code VARCHAR(64) UNIQUE,
    store_name VARCHAR(128) NOT NULL,
    store_type VARCHAR(32) DEFAULT 'DIRECT',
    country_code VARCHAR(8) DEFAULT 'CN',
    city VARCHAR(64),
    district VARCHAR(64),
    address VARCHAR(255),
    longitude NUMERIC(10, 6),
    latitude NUMERIC(10, 6),
    timezone VARCHAR(64) DEFAULT 'Asia/Shanghai',
    contact_phone VARCHAR(32),
    contact_manager VARCHAR(64),
    business_hours TEXT DEFAULT '{"openTime":"10:00","closeTime":"22:00","days":["1","2","3","4","5","6","7"]}',
    special_hours_note VARCHAR(255),
    status VARCHAR(32) DEFAULT 'OPENING',
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    is_deleted INTEGER DEFAULT 0
);

-- ------------------------------------------------------------
-- 3. 行业知识库模块 (Knowledge)
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS knowledge_base (
    id BIGSERIAL PRIMARY KEY,
    tenant_id VARCHAR(64) NOT NULL,
    name VARCHAR(128) NOT NULL,
    industry VARCHAR(64) NOT NULL,
    description TEXT,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS knowledge_document (
    id BIGSERIAL PRIMARY KEY,
    tenant_id VARCHAR(64) NOT NULL,
    knowledge_base_id BIGINT NOT NULL REFERENCES knowledge_base(id),
    title VARCHAR(255) NOT NULL,
    content TEXT NOT NULL,
    embedding vector(1536), -- 向量嵌入
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- ------------------------------------------------------------
-- 4. 内容策划模块 (Content) [前缀 ct_]
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS ct_topic (
    id BIGSERIAL PRIMARY KEY,
    tenant_id VARCHAR(64) NOT NULL,
    title VARCHAR(255) NOT NULL,
    industry VARCHAR(64) NOT NULL,
    target_audience VARCHAR(128),
    hook TEXT,
    score INT DEFAULT 85,
    status VARCHAR(32) DEFAULT 'APPROVED',
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS ct_script (
    id BIGSERIAL PRIMARY KEY,
    tenant_id VARCHAR(64) NOT NULL,
    topic_id BIGINT REFERENCES ct_topic(id),
    title VARCHAR(255) NOT NULL,
    duration INT DEFAULT 30,
    cta TEXT,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS ct_script_scene (
    id BIGSERIAL PRIMARY KEY,
    script_id BIGINT NOT NULL REFERENCES ct_script(id) ON DELETE CASCADE,
    scene_index INT NOT NULL,
    duration INT NOT NULL,
    shot VARCHAR(128),
    visual TEXT,
    voiceover TEXT,
    subtitle TEXT
);

-- ------------------------------------------------------------
-- 5. 素材管理模块 (Media) [前缀 md_]
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS md_media_asset (
    id VARCHAR(64) PRIMARY KEY,
    tenant_id VARCHAR(64) NOT NULL,
    file_name VARCHAR(255) NOT NULL,
    file_url VARCHAR(512) NOT NULL,
    file_type VARCHAR(32) NOT NULL, -- VIDEO, IMAGE, AUDIO
    file_size BIGINT,
    duration INT,
    tags JSONB,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- ------------------------------------------------------------
-- 6. 视频生产与任务模块 (Video) [前缀 vd_]
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS vd_video_project (
    id VARCHAR(64) PRIMARY KEY,
    tenant_id VARCHAR(64) NOT NULL,
    script_id BIGINT REFERENCES ct_script(id),
    title VARCHAR(255) NOT NULL,
    aspect_ratio VARCHAR(16) DEFAULT '9:16',
    status VARCHAR(32) DEFAULT 'EDITING',
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS vd_render_task (
    id VARCHAR(64) PRIMARY KEY,
    tenant_id VARCHAR(64) NOT NULL,
    project_id VARCHAR(64) NOT NULL REFERENCES vd_video_project(id),
    output_url VARCHAR(512),
    progress INT DEFAULT 0,
    status VARCHAR(32) DEFAULT 'QUEUED', -- QUEUED, PROCESSING, COMPLETED, FAILED
    error_message TEXT,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- ------------------------------------------------------------
-- 7. 审核与矩阵发布模块 (Publishing) [前缀 pb_]
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS pb_platform_account (
    id BIGSERIAL PRIMARY KEY,
    tenant_id VARCHAR(64) NOT NULL,
    platform VARCHAR(32) NOT NULL, -- DOUYIN, KUAISHOU, WECHAT_CHANNELS, RED
    account_name VARCHAR(128) NOT NULL,
    account_uid VARCHAR(128),
    access_token_encrypted TEXT,
    status VARCHAR(32) DEFAULT 'ACTIVE'
);

CREATE TABLE IF NOT EXISTS pb_publish_task (
    id BIGSERIAL PRIMARY KEY,
    tenant_id VARCHAR(64) NOT NULL,
    render_task_id VARCHAR(64) REFERENCES vd_render_task(id),
    platform VARCHAR(32) NOT NULL,
    scheduled_at TIMESTAMP WITH TIME ZONE,
    status VARCHAR(32) DEFAULT 'PENDING',
    publish_url VARCHAR(512),
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- ------------------------------------------------------------
-- 8. 客户线索管理模块 (CRM) [前缀 crm_]
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS crm_customer_lead (
    id BIGSERIAL PRIMARY KEY,
    tenant_id VARCHAR(64) NOT NULL,
    customer_name VARCHAR(64),
    phone VARCHAR(32),
    channel VARCHAR(32),
    intention VARCHAR(32) DEFAULT 'MEDIUM', -- LOW, MEDIUM, HIGH
    consult_content TEXT,
    status VARCHAR(32) DEFAULT 'PENDING', -- PENDING, CONTACTED, APPOINTED, WON
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- ------------------------------------------------------------
-- 9. 订阅计费与算力模块 (Billing)
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS billing_subscription (
    id BIGSERIAL PRIMARY KEY,
    tenant_id VARCHAR(64) NOT NULL UNIQUE,
    plan_name VARCHAR(64) NOT NULL,
    compute_credits_total INT DEFAULT 1000,
    compute_credits_used INT DEFAULT 0,
    expires_at TIMESTAMP WITH TIME ZONE,
    status VARCHAR(32) DEFAULT 'ACTIVE'
);
