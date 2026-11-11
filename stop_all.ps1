# VideoReach AI 一键优雅停止服务脚本 (PowerShell)
Write-Host "==========================================" -ForegroundColor Cyan
Write-Host "  VideoReach AI · 正在停止全栈服务        " -ForegroundColor Cyan
Write-Host "==========================================" -ForegroundColor Cyan

$portsToStop = @(8002, 8080, 3002)

foreach ($port in $portsToStop) {
    $connections = Get-NetTCPConnection -LocalPort $port -ErrorAction SilentlyContinue
    if ($connections) {
        $pids = $connections | Select-Object -ExpandProperty OwningProcess -Unique
        foreach ($p in $pids) {
            try {
                Stop-Process -Id $p -Force -ErrorAction SilentlyContinue
                Write-Host "  [STOPPED] 进程 PID $p (端口 $port)" -ForegroundColor Yellow
            } catch {}
        }
    }
}

Write-Host "`n若需同时关闭 WSL Docker 中间件容器，请执行: .\deploy\wsl_stop.ps1" -ForegroundColor Gray
Write-Host "全栈应用层服务已成功停止。" -ForegroundColor Green
