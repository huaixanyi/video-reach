-- ============================================================
-- VideoReach AI - RBAC 权限与角色菜单体系 (PostgreSQL 16)
-- 包含：用户主档扩展、角色表、菜单权限表、角色菜单关联表、用户角色关联表
-- ============================================================

-- 1. 角色主档表 (sys_role)
CREATE TABLE IF NOT EXISTS sys_role (
    id BIGSERIAL PRIMARY KEY,
    tenant_id VARCHAR(64) NOT NULL REFERENCES sys_tenant(id) ON DELETE CASCADE,
    role_code VARCHAR(64) NOT NULL,
    role_name VARCHAR(128) NOT NULL,
    description VARCHAR(512),
    status VARCHAR(32) DEFAULT 'ACTIVE',
    is_system BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uk_sys_role_tenant_code UNIQUE (tenant_id, role_code)
);

-- 2. 菜单权限主档表 (sys_menu)
CREATE TABLE IF NOT EXISTS sys_menu (
    id BIGSERIAL PRIMARY KEY,
    parent_id BIGINT DEFAULT 0,
    menu_name VARCHAR(128) NOT NULL,
    menu_code VARCHAR(64) NOT NULL UNIQUE,
    path VARCHAR(256),
    component VARCHAR(256),
    icon VARCHAR(64),
    sort_order INT DEFAULT 0,
    menu_type VARCHAR(32) DEFAULT 'MENU', -- 'DIRECTORY', 'MENU', 'BUTTON'
    permission_tag VARCHAR(128),
    status VARCHAR(32) DEFAULT 'ACTIVE',
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- 3. 用户与角色关联表 (sys_user_role)
CREATE TABLE IF NOT EXISTS sys_user_role (
    id BIGSERIAL PRIMARY KEY,
    tenant_id VARCHAR(64) NOT NULL,
    user_id BIGINT NOT NULL REFERENCES sys_user(id) ON DELETE CASCADE,
    role_id BIGINT NOT NULL REFERENCES sys_role(id) ON DELETE CASCADE,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uk_sys_user_role UNIQUE (user_id, role_id)
);

-- 4. 角色与菜单权限关联表 (sys_role_menu)
CREATE TABLE IF NOT EXISTS sys_role_menu (
    id BIGSERIAL PRIMARY KEY,
    role_id BIGINT NOT NULL REFERENCES sys_role(id) ON DELETE CASCADE,
    menu_id BIGINT NOT NULL REFERENCES sys_menu(id) ON DELETE CASCADE,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uk_sys_role_menu UNIQUE (role_id, menu_id)
);
