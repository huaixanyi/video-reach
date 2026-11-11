# VideoReach AI API 规范与接口契约

## 1. 响应格式规范

所有向前端暴露的接口均采用统一结构包裹：

```json
{
  "code": 200,
  "message": "success",
  "data": {},
  "timestamp": 1793740000000
}
```

## 2. 核心接口概览

| 模块 | 方法 | 路径 | 说明 |
| :--- | :--- | :--- | :--- |
| **选题策划** | `POST` | `/api/v1/content/topics/generate` | 输入行业与受众，AI 批量输出高完播选题 |
| **脚本生成** | `POST` | `/api/v1/content/scripts/generate` | 针对指定选题生成结构化分镜头脚本 |
| **视频渲染** | `POST` | `/api/v1/video/render` | 提交剪辑时间轴，进入后台异步渲染流水线 |
| **任务进度** | `GET` | `/api/v1/video/tasks/{id}/progress`| 查询渲染任务进度或通过 SSE 监听 |
| **线索跟进** | `GET` | `/api/v1/crm/leads` | 获取全渠道私信与表单留资线索列表 |
| **状态流转** | `PUT` | `/api/v1/crm/leads/{id}/status` | 更新线索状态（待跟进/已联系/已预约/已成交） |
