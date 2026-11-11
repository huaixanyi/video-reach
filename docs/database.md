# VideoReach AI 数据库设计规范

## 1. 核心设计原则

- **统一单体库**：第一阶段采用一套统一的 PostgreSQL 16 数据库实例与连接池。
- **多租户数据隔离**：所有涉商户业务表必须包含 `tenant_id` 字段，配合 MyBatis Plus 租户插件实现行级自动过滤。
- **业务前缀规范**：
  - `sys_`: 系统管理相关
  - `ct_`: 内容选题与分镜脚本 (`ct_topic`, `ct_script`, `ct_script_scene`)
  - `md_`: 素材与媒体资产 (`md_media_asset`)
  - `vd_`: 视频项目与渲染任务 (`vd_video_project`, `vd_render_task`)
  - `pb_`: 审核与发布平台 (`pb_platform_account`, `pb_publish_task`)
  - `crm_`: 客户线索管理 (`crm_customer_lead`)
  - `billing_`: 计费与算力点数 (`billing_subscription`)
- **向量增强**：集成 `pgvector` 扩展，`embedding vector(1536)` 字段支持直接基于余弦距离检索行业相关知识文档。
