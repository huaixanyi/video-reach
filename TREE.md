如果不做微服务拆分，我建议采用 模块化单体架构（Modular Monolith）。

这里要区分两个概念：

- 服务拆分：是否部署成多个独立进程、服务。
- 模块拆分：代码、业务、数据库表、职责是否独立。

你完全可以只有一个 Spring Boot 项目，但内部划分成多个业务模块。Python AI 和视频处理也可以各自有清晰的内部模块。

我建议你的项目采用：前端按业务中心拆分，Java按领域模块拆分，Python按AI和视频能力拆分。

# 一、整体项目结构

建议采用三个代码仓库（或者一个 Monorepo 下的三个顶层项目）。

```
ai-video-growth/
│
├── frontend/                  # Next.js 前端
│
├── backend/                   # Spring Boot 业务后端
│
├── ai-engine/                 # Python AI与视频引擎
│
├── deploy/                    # 部署配置
│
└── docs/                      # 技术文档
```

三个项目分别承担不同职责。

Frontend · Next.js

负责界面、交互、业务流程展示

- 商家工作台
- AI内容生产中心
- 视频运营中心
- 商家增长中心
- 平台管理后台

Backend · Spring Boot

一个应用、多个业务领域模块

- 商家领域
- 内容领域
- 视频项目领域
- 发布领域
- 数据分析领域
- 订阅计费领域
- CRM领域

AI Engine · FastAPI

一个Python应用，内部模块化

- AI选题
- AI脚本
- RAG知识库
- 素材理解
- AI配音
- 视频剪辑
- 视频渲染

# 二、Java后端怎么拆模块？

我建议拆成10个一级业务模块，而不是把之前12个子系统全部变成独立服务。

## 1. Java项目目录结构

建议使用 Maven 多模块工程。

```
backend/
│
├── pom.xml
│
├── app/                        # 启动模块
│
├── common/                     # 公共基础模块
│   ├── common-core/
│   ├── common-web/
│   ├── common-security/
│   ├── common-redis/
│   └── common-mq/
│
├── modules/
│   │
│   ├── system/                 # 系统管理
│   ├── merchant/               # 商家管理
│   ├── knowledge/              # 行业知识库
│   ├── content/                # 内容策划
│   ├── media/                  # 素材管理
│   ├── video/                  # 视频项目管理
│   ├── publishing/             # 审核与发布
│   ├── analytics/              # 数据分析
│   ├── crm/                    # 客户线索
│   └── billing/                # 订阅计费
│
└── integration/                # 外部平台适配
    ├── tiktok/
    ├── instagram/
    ├── youtube/
    ├── stripe/
    └── paddle/
```

这里的模块都是同一个 Spring Boot 应用内部的 Maven 子模块，不是独立部署的微服务。

## 2. 各模块具体职责

| Java模块   | 核心职责     | 主要业务                 |
| ---------- | ------------ | ------------------------ |
| system     | 系统管理     | 用户、角色、权限、租户   |
| merchant   | 商家管理     | 门店、品牌、商品、服务   |
| knowledge  | 知识库管理   | 行业资料、品牌知识       |
| content    | 内容策划     | 选题、脚本、分镜         |
| media      | 素材管理     | 图片、视频、音频、授权   |
| video      | 视频项目管理 | 视频项目、时间轴、任务   |
| publishing | 审核发布     | 内容审核、平台账号、排期 |
| analytics  | 数据分析     | 播放、互动、转化         |
| crm        | 客户管理     | 线索、跟进、预约、成交   |
| billing    | 订阅计费     | 套餐、额度、支付、续费   |

注意：知识库的实际向量检索可以由 Python 执行，Java 的 knowledge 模块负责知识资料、权限和业务元数据管理。

# 三、每个业务模块内部如何组织？

不要把所有业务代码都堆在 Controller、Service、Mapper 三层目录。

建议每个模块采用 DDD 风格的分层结构。

例如 `content` 模块：

```
content/
│
└── src/main/java/com/yourapp/content/
    │
    ├── controller/
    │   ├── TopicController.java
    │   └── ScriptController.java
    │
    ├── application/
    │   ├── TopicApplicationService.java
    │   ├── ScriptApplicationService.java
    │   └── ContentWorkflowService.java
    │
    ├── domain/
    │   ├── topic/
    │   │   ├── Topic.java
    │   │   ├── TopicRepository.java
    │   │   └── TopicStatus.java
    │   │
    │   └── script/
    │       ├── Script.java
    │       ├── ScriptScene.java
    │       └── ScriptRepository.java
    │
    ├── infrastructure/
    │   ├── persistence/
    │   ├── client/
    │   └── config/
    │
    └── dto/
```

其他模块采用类似结构。

关键原则：模块之间通过接口调用，不要直接访问其他模块的 Mapper 或 Repository。

例如：

```
content
   |
   | 调用素材查询接口
   ↓
media
```

而不是：

```
// 不推荐：直接调用其他模块的Mapper
mediaMapper.selectById(id);
```

建议通过模块暴露的应用接口：

```
mediaQueryService.getAsset(assetId);
```

这样将来需要拆分服务时，迁移成本会小很多。

# 四、Python AI引擎怎么拆模块？

Python 不需要按照 Java 的业务领域完全复制一遍。

它主要负责 AI 算法、模型调用和视频处理。

```
ai-engine/
│
├── app/
│   ├── main.py
│   │
│   ├── api/
│   │   ├── topic.py
│   │   ├── script.py
│   │   ├── material.py
│   │   └── video.py
│   │
│   ├── ai/
│   │   ├── llm/
│   │   ├── agent/
│   │   ├── rag/
│   │   ├── prompt/
│   │   └── workflow/
│   │
│   ├── topic_engine/
│   │   ├── topic_generator.py
│   │   ├── topic_analyzer.py
│   │   └── topic_scorer.py
│   │
│   ├── script_engine/
│   │   ├── script_generator.py
│   │   ├── storyboard.py
│   │   └── script_optimizer.py
│   │
│   ├── media_engine/
│   │   ├── video_analyzer.py
│   │   ├── scene_detector.py
│   │   └── material_matcher.py
│   │
│   ├── speech_engine/
│   │   ├── asr.py
│   │   └── tts.py
│   │
│   ├── video_engine/
│   │   ├── editor.py
│   │   ├── timeline.py
│   │   ├── subtitle.py
│   │   ├── compositor.py
│   │   └── renderer.py
│   │
│   └── infrastructure/
│       ├── storage.py
│       ├── queue.py
│       └── model_provider.py
│
└── requirements.txt
```

这样 Python 项目内部职责清楚，但仍然是一个代码项目。

后期视频渲染任务量增长时，可以把 `video_engine` 独立部署成 Worker，不必重新设计整个系统。

# 五、前端怎么拆模块？

前端我建议按你之前的四个子项目组织，而不是按照后端技术模块组织。

```
frontend/
│
├── src/
│   │
│   ├── app/
│   │
│   ├── modules/
│   │   │
│   │   ├── workspace/
│   │   │   ├── dashboard/
│   │   │   └── merchant/
│   │   │
│   │   ├── content-center/
│   │   │   ├── topics/
│   │   │   ├── scripts/
│   │   │   ├── assets/
│   │   │   └── editor/
│   │   │
│   │   ├── operation-center/
│   │   │   ├── review/
│   │   │   ├── publishing/
│   │   │   └── analytics/
│   │   │
│   │   ├── growth-center/
│   │   │   └── crm/
│   │   │
│   │   └── admin/
│   │       ├── system/
│   │       └── billing/
│   │
│   ├── components/
│   ├── hooks/
│   ├── services/
│   ├── stores/
│   ├── layouts/
│   └── types/
```

这里还有一个特别需要注意的地方：

视频编辑器应该作为一个独立的前端功能域。

它的时间轴、轨道、素材拖拽、预览状态、剪辑操作都比较复杂，不要和普通后台表格页面混在一起。

# 六、数据库怎么拆？

不做微服务，不代表所有业务表混在一起。

我建议：

- 使用一个 PostgreSQL 数据库。
- 使用同一套数据库连接池。
- 按业务模块管理数据表。
- 所有商家业务表带 `tenant_id`。
- 模块之间使用业务ID关联。

例如：

| 模块       | 核心数据表                                          |
| ---------- | --------------------------------------------------- |
| system     | sys_user、sys_role、tenant                          |
| merchant   | merchant、store、product、service                   |
| knowledge  | knowledge_base、knowledge_document                  |
| content    | topic、script、script_scene                         |
| media      | media_asset、media_tag、media_license               |
| video      | video_project、video_track、video_clip、render_task |
| publishing | platform_account、publish_task、review_record       |
| analytics  | video_metric、conversion_record                     |
| crm        | customer_lead、lead_followup、appointment           |
| billing    | subscription、plan、payment、usage_record           |

建议给各模块规定表名前缀或独立命名规范。

例如：

```
ct_  内容模块
md_  素材模块
vd_  视频模块
pb_  发布模块
crm_ 客户模块
```

另外，AI视频处理的任务状态、进度和文件信息可以由 Java 保存，实际文件放在对象存储中。

# 七、最重要：模块之间如何协作？

举个完整例子。

用户在前端点击「生成短视频」。

## 短视频生产业务流程

1. content 模块

   创建选题、脚本和分镜。

2. media 模块

   查询素材，获取素材文件地址和授权信息。

3. video 模块

   创建视频项目和渲染任务。

4. Python AI Engine

   完成素材匹配、字幕、配音、剪辑和渲染。

5. video 模块

   接收任务结果，保存成片信息和任务状态。

6. publishing 模块

   进入视频审核流程，审核通过后才能安排发布。

7. analytics 模块

   后续收集视频表现和客户转化数据。

建议通过 RabbitMQ 实现异步任务调度，任务消息只传递业务ID、租户ID和任务类型，不直接传输视频文件。

同时设计任务幂等、失败重试、超时处理和结果回调。

# 八、第一阶段到底应该开发哪些模块？

这里我建议控制范围。

不要一开始就开发全部10个Java模块和所有Python能力。

第一阶段：MVP

优先开发

先完成以下模块：

- system：用户、租户、权限
- merchant：商家、门店、产品
- content：选题、脚本、分镜
- media：素材上传和管理
- video：视频项目和渲染任务
- publishing：审核、人工发布记录
- billing：基础套餐和用量统计

第二阶段：商业运营

- analytics：数据分析

- crm：客户线索

- knowledge：行业知识库增强

- AI优化：内容策略迭代

  第三阶段：规模化

- 多平台官方接口

- 国际化和多币种

- Stripe / Paddle

- 多门店、代理商工作空间

- 视频渲染 Worker 独立扩容

# 九、我的最终架构建议

| 层级           | 数量                   | 部署方式     |
| -------------- | ---------------------- | ------------ |
| Next.js        | 1个项目                | 1个前端应用  |
| Spring Boot    | 1个项目                | 1个业务应用  |
| Python FastAPI | 1个项目                | 1个AI应用    |
| 视频 Worker    | 初期可与AI项目共用代码 | 异步任务进程 |
| PostgreSQL     | 1套                    | 统一数据库   |
| Redis          | 1套                    | 统一缓存     |
| RabbitMQ       | 1套                    | 异步消息     |
| MinIO / S3     | 1套                    | 文件存储     |

最核心的原则：业务模块独立，部署单元尽量少。

你现在这个项目，最合适的不是微服务架构，而是：

- 前端：按子项目模块管理。
- Java：按DDD领域模块管理。
- Python：按AI能力模块管理。
- 数据库：按业务边界管理。
- 部署：按应用进程管理。

这样既能避免早期微服务带来的部署、通信和运维成本，也为后续独立扩容视频渲染、AI推理和业务服务保留了空间。