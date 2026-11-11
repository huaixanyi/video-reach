# VideoReach AI - WSL Middleware Stop Script
Write-Host "Stopping WSL middleware containers..." -ForegroundColor Yellow
wsl -d Ubuntu -e bash -c "cd /mnt/d/01/ai-operation/deploy && docker compose down"
Write-Host "WSL middleware containers stopped." -ForegroundColor Green
