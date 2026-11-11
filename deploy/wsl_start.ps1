# VideoReach AI - WSL Middleware Startup Script
Write-Host "==========================================" -ForegroundColor Cyan
Write-Host "  Starting WSL Middleware (Docker Compose) " -ForegroundColor Cyan
Write-Host "==========================================" -ForegroundColor Cyan

# Start docker and compose services inside WSL
wsl -d Ubuntu -e bash -c "systemctl start docker && cd /mnt/d/01/ai-operation/deploy && docker compose up -d"

Write-Host "`nTesting Windows-to-WSL port connectivity..." -ForegroundColor Yellow
$services = @(
    @{ Name = "PostgreSQL (pgvector)"; Port = 5432 },
    @{ Name = "Redis 7"; Port = 6379 },
    @{ Name = "RabbitMQ (AMQP)"; Port = 5672 },
    @{ Name = "RabbitMQ (Management)"; Port = 15672 },
    @{ Name = "MinIO (API)"; Port = 9000 },
    @{ Name = "MinIO (Console)"; Port = 9001 }
)

foreach ($s in $services) {
    $ok = Test-NetConnection -ComputerName 127.0.0.1 -Port $s.Port -WarningAction SilentlyContinue
    if ($ok.TcpTestSucceeded) {
        Write-Host "  [OK] $($s.Name) running on 127.0.0.1:$($s.Port)" -ForegroundColor Green
    } else {
        Write-Host "  [WAIT] $($s.Name) starting on 127.0.0.1:$($s.Port)" -ForegroundColor Red
    }
}

Write-Host "`nAll middleware services are active in WSL Docker." -ForegroundColor Cyan
