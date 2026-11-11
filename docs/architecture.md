# VideoReach AI 系统架构设计文档

本项目采用 **模块化单体架构（Modular Monolith）**，兼顾初期单进程低运维成本与远期微服务平滑拆分能力。

## 1. 顶层工程分工

```
ai-video-growth/
├── frontend/                  # Next.js 16 + React 19 + TypeScript + Tailwind CSS
├── backend/                   # Spring Boot 3 + Java 21 (Maven 多模块领域中台)
├── ai-engine/                 # Python 3.12 + FastAPI + Agent + FFmpeg (AI与视频渲染引擎)
├── deploy/                    # Docker Compose, Nginx, PostgreSQL + pgvector
└── docs/                      # 架构、数据库与接口设计文档
```

## 2. Java 业务中台模块划分 (10大领域模块)

1. `system`: 用户、角色、权限与租户隔离 (`tenant_id`)
2. `merchant`: 商家品牌、多门店、产品与服务
3. `knowledge`: 行业知识库、品牌资产业务元数据（向量检索委托 Python RAG）
4. `content`: AI 选题、脚本策划、分镜头管理（采用 DDD 架构：controller, application, domain, infrastructure, dto）
5. `media`: 媒体素材库、音视频上传、标签分类与商用版权授权
6. `video`: 视频项目工程、时间轴轨道、剪辑草稿与渲染任务调度
7. `publishing`: 内容合规审核、平台账号授权、矩阵排期发布
8. `analytics`: 播放量、完播率、互动与全链路漏斗分析
9. `crm`: 客户线索、意向评分、到店预约与跟进转化
10. `billing`: 订阅套餐、算力点数计量、订单与充值

## 3. Python AI 引擎分工

- **选题引擎 (`topic_engine`)**：基于 LLM 与热点进行选题生成与完播评分
- **脚本引擎 (`script_engine`)**：结构化 JSON 分镜输出与提示词工程优化
- **素材引擎 (`media_engine`)**：视频关键帧解析、场景识别与智能镜头匹配
- **语音引擎 (`speech_engine`)**：ASR 语音转字幕与高保真 TTS 配音驱动
- **视频引擎 (`video_engine`)**：时间轴合成、字幕压制与 FFmpeg 异步渲染流水线

## 4. 服务间通信机制

- **前端 → Java 中台**：RESTful API / Server-Sent Events (SSE 任务进度)
- **Java → Python AI**：内部 HTTP 调用（高频计算）与 RabbitMQ 异步任务消费（视频渲染 Worker）
- **持久化与缓存**：PostgreSQL 16 (业务数据 + pgvector 向量) + Redis 7 (缓存与会话)
