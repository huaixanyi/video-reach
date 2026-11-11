# VideoReach AI · 中间件连接与运维指南 (MIDDLEWARE)

本项目所有基础中间件均已容器化部署于本地 **WSL 2 (Ubuntu)** Docker 环境中。基于 WSL 2 的 Localhost Forwarding（本地环回自动映射机制），在 Windows 宿主机上可直接使用 `127.0.0.1` 或 `localhost` 进行亚毫秒级低延迟连接，无需开启外部 SSH 隧道。

---

## 📊 1. 中间件连接信息与凭证总览

| 核心组件 | 服务类型 | 宿主机地址 & 端口 | 用户名 / 账号 | 密码 / 密钥 | 默认数据库 / 存储桶 | 推荐访问方式 / GUI 客户端 |
|:---|:---:|:---:|:---:|:---:|:---:|:---:|
| **PostgreSQL 16**<br>*(含 pgvector 向量扩展)* | 关系型主库 / 向量知识库 | `127.0.0.1:5432` | `postgres` | `postgrespassword` | `videoreach` | DBeaver / Navicat / DataGrip / pgAdmin |
| **Redis 7.2** | 高性能缓存 / 分布式锁 | `127.0.0.1:6379` | *(默认无)* | `redispassword` | `db 0` | RedisInsight / Another Redis Desktop Manager |
| **RabbitMQ 3.13** | **Web 管理后台 (Management)**<br>AMQP 消息总线 | **`http://localhost:15672`**<br>`127.0.0.1:5672` | `guest` | `guest` | `/` (默认 VHost) | **浏览器直接访问 Web 控制台** |
| **MinIO** | **Web 控制台 (Console)**<br>S3 API 存储端点 | **`http://localhost:9001`**<br>`http://localhost:9000` | `minioadmin` | `minioadminpassword` | `videoreach`<br>`videoreach-videos`<br>`videoreach-covers`<br>`videoreach-audios` | **浏览器直接访问 Web 控制台** |
| **Python AI Engine** | 音视频渲染 / TTS 合成引擎 | **`http://127.0.0.1:8002`** | *(无)* | *(无)* | API 文档：`/docs` | 浏览器访问 FastAPI Swagger 交互文档 |

---

## 🌐 2. 浏览器 Web 控制台快捷访问

无需安装任何客户端，直接在浏览器中打开：

1. **RabbitMQ 消息队列管理后台**：
   - 访问地址：[http://localhost:15672](http://localhost:15672)
   - 登录账号：`guest`
   - 登录密码：`guest`
   - 核心监控指标：可查看推流队列 `videoreach.publish.queue` 和渲染队列 `videoreach.render.queue` 的消费速率与积压情况。

2. **MinIO 视频对象存储管理控制台**：
   - 访问地址：[http://localhost:9001](http://localhost:9001)
   - 登录账号：`minioadmin`
   - 登录密码：`minioadminpassword`
   - 功能：在线浏览、上传、下载 1080P 高清成片、TTS 口播音轨与分镜首帧海报。

3. **Python AI 渲染引擎 Swagger 接口文档**：
   - 访问地址：[http://127.0.0.1:8002/docs](http://127.0.0.1:8002/docs)
   - 功能：在线调试 FFmpeg 视频合成、Edge-TTS 口播配音、DeepSeek 台本生成接口。

---

## 💻 3. 数据库与缓存客户端连接配置 (GUI)

### 3.1 PostgreSQL 16 (DBeaver / Navicat / DataGrip)
- **Host (主机)**: `localhost` 或 `127.0.0.1`
- **Port (端口)**: `5432`
- **Database (数据库)**: `videoreach`
- **Username (用户名)**: `postgres`
- **Password (密码)**: `postgrespassword`
- **JDBC URL**:
  ```text
  jdbc:postgresql://localhost:5432/videoreach?sslmode=disable
  ```
- **pgvector 向量支持验证 SQL**：
  ```sql
  -- 验证向量插件是否已正常加载
  SELECT * FROM pg_extension WHERE extname = 'vector';
  -- 验证知识库切片向量维度 (768 维)
  SELECT id, title, vector_dims(embedding) FROM kb_document_chunk LIMIT 5;
  ```

### 3.2 Redis 7.2 (RedisInsight / Another Redis Desktop Manager)
- **Host (主机)**: `localhost` 或 `127.0.0.1`
- **Port (端口)**: `6379`
- **Auth / Password (密码)**: `redispassword`
- **SSL**: 关闭 (Disabled)

---

## ⌨️ 4. 终端常用命令行直连与调试

在 Windows PowerShell 或 CMD 中执行以下命令，可直接穿透进入 WSL 容器内交互：

### 4.1 进入 PostgreSQL 命令行交互 (`psql`)
```powershell
wsl docker exec -it videoreach-postgres psql -U postgres -d videoreach
```
> 常用 psql 指令：
> - `\dt` ：列出当前库中所有的 30+ 张业务表
> - `\d+ 表名` ：查看特定表的详细字段、类型及索引
> - `\q` ：退出命令行

### 4.2 进入 Redis 命令行交互 (`redis-cli`)
```powershell
wsl docker exec -it videoreach-redis redis-cli -a redispassword
```
> 常用 redis-cli 指令：
> - `keys *` ：列出所有缓存 Key
> - `info memory` ：查看 Redis 内存占用与碎片率
> - `exit` ：退出命令行

### 4.3 查看各容器运行状态与端口
```powershell
wsl docker ps --format "table {{.Names}}\t{{.Status}}\t{{.Ports}}"
```

---

## 🛠️ 5. 一键启停与自检运维脚本

项目在根目录的 `deploy/` 文件夹下提供了自动化 PowerShell 运维脚本：

### 5.1 一键启动全部中间件并自检端口连通性
```powershell
.\deploy\wsl_start.ps1
```
脚本将自动唤起 WSL Ubuntu Docker，启动 `videoreach-postgres`、`videoreach-redis`、`videoreach-rabbitmq`、`videoreach-minio`，并对 5432、6379、5672、15672、9000、9001 六大端口进行 TCP 探活。

### 5.2 一键优雅停止全部中间件
```powershell
.\deploy\wsl_stop.ps1
```

---

## ⚙️ 6. 后端服务配置参考 (`application.yml`)

Spring Boot 3 业务中台连接中间件的标准配置位于 `backend/app/src/main/resources/application.yml`：

```yaml
spring:
  # 1. 关系型数据库与向量库
  datasource:
    url: jdbc:postgresql://localhost:5432/videoreach?sslmode=disable
    username: postgres
    password: postgrespassword
    driver-class-name: org.postgresql.Driver

  # 2. Redis 缓存
  data:
    redis:
      host: localhost
      port: 6379
      password: redispassword

  # 3. RabbitMQ 异步管道
  rabbitmq:
    host: localhost
    port: 5672
    username: guest
    password: guest

# 4. MinIO 视频存储配置
minio:
  endpoint: http://localhost:9000
  access-key: minioadmin
  secret-key: minioadminpassword
  bucket-name: videoreach

# 5. Python AI 引擎调用地址
ai-engine:
  base-url: http://localhost:8002
```
