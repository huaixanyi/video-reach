# VideoReach AI · 短视频制作平台

- 使用的AI工具

	- vscode + claude code插件 （主要做复杂算法层）

		- claude code调用模型：GPT-6.1-sol (High)

	- chatgpt桌面版中codex （主要做复杂算法层）

		- 调用模型：GPT-6.1-sol (High)

	- Antigravity CLI （主要配合skill做前端UI层）

		- 调用模型：Gemini 3.8 Flash (High) + Gemini 4 Argon

- AI对话记录：见仓库文件夹（chat-session）

---

## 📚 核心文档索引

- 🔌 [**中间件连接与运维指南 (MIDDLEWARE.md)**](./MIDDLEWARE.md)：包含 PostgreSQL (pgvector)、Redis 7、RabbitMQ、MinIO、Python AI 引擎的连接方式、账号密码、Web 管理后台入口与一键运维脚本。
- 📊 [**全项目拆分推进总表 (PROJECT_PROGRESS.md)**](./PROJECT_PROGRESS.md)：13 大子系统 100% 全栈里程碑与各模块交付验收详情。
- 🏗️ [**系统架构与代码设计说明 (CODE_DESIGN.md)**](./CODE_DESIGN.md)：多租户上下文、架构分层与技术栈标准。

---

## ⚡ 核心中间件连接快速索引

| 组件 | 宿主机地址 & 端口 | 账号 / 用户名 | 密码 / 密钥 | 默认库/桶 | 访问入口 |
|:---|:---:|:---:|:---:|:---:|:---:|
| **PostgreSQL 16 (pgvector)** | `127.0.0.1:5432` | `postgres` | `postgrespassword` | `videoreach` | DBeaver / Navicat / psql |
| **Redis 7.2** | `127.0.0.1:6379` | *(无)* | `redispassword` | `db 0` | RedisInsight / redis-cli |
| **RabbitMQ 3.13** | `127.0.0.1:5672` | `guest` | `guest` | `/` | Web 管理后台：[http://localhost:15672](http://localhost:15672) |
| **MinIO 对象存储** | `127.0.0.1:9000` | `minioadmin` | `minioadminpassword` | `videoreach` | Web 控制台：[http://localhost:9001](http://localhost:9001) |
| **Python AI 渲染引擎** | `127.0.0.1:8002` | *(无)* | *(无)* | `/docs` | Swagger 接口：[http://127.0.0.1:8002/docs](http://127.0.0.1:8002/docs) |

详细连接与运维指引请参阅 [**MIDDLEWARE.md**](./MIDDLEWARE.md)。
