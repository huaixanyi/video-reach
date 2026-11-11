# VideoReach AI 一键启动所有服务脚本 (PowerShell)
Write-Host "==========================================" -ForegroundColor Cyan
Write-Host "  VideoReach AI · 正在启动完整全栈项目    " -ForegroundColor Cyan
Write-Host "==========================================" -ForegroundColor Cyan

# 1. 启动并检测 WSL Docker 中间件
Write-Host "`n[1/4] 检测与启动 WSL Docker 中间件 (PG/Redis/RabbitMQ/MinIO)..." -ForegroundColor Yellow
& ".\deploy\wsl_start.ps1"

# 2. 启动 Python AI 渲染引擎 (Port: 8002)
Write-Host "`n[2/4] 启动 Python AI 渲染引擎 (Port 8002)..." -ForegroundColor Yellow
$aiPortTest = Test-NetConnection -ComputerName 127.0.0.1 -Port 8002 -WarningAction SilentlyContinue
if (-not $aiPortTest.TcpTestSucceeded) {
    Start-Process -FilePath "powershell.exe" -ArgumentList "-NoExit", "-Command", "cd '$PSScriptRoot\ai-engine'; python -m uvicorn app.main:app --host 0.0.0.0 --port 8002" -WindowStyle Minimized
    Start-Sleep -Seconds 3
    Write-Host "  [OK] Python AI Engine 启动完成: http://127.0.0.1:8002/docs" -ForegroundColor Green
} else {
    Write-Host "  [OK] Python AI Engine 已在运行: http://127.0.0.1:8002/docs" -ForegroundColor Green
}

# 3. 启动 Spring Boot 业务中台 (Port: 8080)
Write-Host "`n[3/4] 启动 Spring Boot 业务后端 (Port 8080)..." -ForegroundColor Yellow
$backendPortTest = Test-NetConnection -ComputerName 127.0.0.1 -Port 8080 -WarningAction SilentlyContinue
if (-not $backendPortTest.TcpTestSucceeded) {
    Start-Process -FilePath "powershell.exe" -ArgumentList "-NoExit", "-Command", "cd '$PSScriptRoot\backend'; mvn -pl app spring-boot:run" -WindowStyle Minimized
    Write-Host "  后端正在后台编译加载中，通常需 5~10 秒..." -ForegroundColor Gray
} else {
    Write-Host "  [OK] Spring Boot 业务中台已在运行: http://127.0.0.1:8080" -ForegroundColor Green
}

# 4. 启动 Next.js 前端商家工作台 (Port: 3002)
Write-Host "`n[4/4] 启动 Next.js 前端商家工作台 (Port 3002)..." -ForegroundColor Yellow
$frontendPortTest = Test-NetConnection -ComputerName 127.0.0.1 -Port 3002 -WarningAction SilentlyContinue
if (-not $frontendPortTest.TcpTestSucceeded) {
    Start-Process -FilePath "powershell.exe" -ArgumentList "-NoExit", "-Command", "cd '$PSScriptRoot\frontend'; pnpm dev -p 3002" -WindowStyle Minimized
    Start-Sleep -Seconds 2
    Write-Host "  [OK] 前端商家工作台启动完成: http://localhost:3002" -ForegroundColor Green
} else {
    Write-Host "  [OK] 前端商家工作台已在运行: http://localhost:3002" -ForegroundColor Green
}

Write-Host "`n==========================================" -ForegroundColor Green
Write-Host "  全栈服务启动就绪！请访问前端入口：" -ForegroundColor Green
Write-Host "  👉 前端工作台: http://localhost:3002" -ForegroundColor Cyan
Write-Host "  👉 AI 接口文档: http://127.0.0.1:8002/docs" -ForegroundColor Cyan
Write-Host "  👉 RabbitMQ 后台: http://localhost:15672 (guest/guest)" -ForegroundColor Cyan
Write-Host "  👉 MinIO 控制台: http://localhost:9001 (minioadmin/minioadminpassword)" -ForegroundColor Cyan
Write-Host "==========================================" -ForegroundColor Green
