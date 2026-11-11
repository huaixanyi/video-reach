import paramiko
import sys
import io

if sys.platform == "win32":
    sys.stdout = io.TextIOWrapper(sys.stdout.buffer, encoding='utf-8', errors='replace')

key = paramiko.RSAKey.from_private_key_file(".ssh/ssh-key-2026-07-17.key")
ssh = paramiko.SSHClient()
ssh.set_missing_host_key_policy(paramiko.AutoAddPolicy())
ssh.connect("158.101.153.188", 22, "ubuntu", pkey=key)

commands = [
    "docker exec videoreach-postgres psql -U postgres -d videoreach -c '\\dt'",
    "docker exec videoreach-postgres psql -U postgres -d videoreach -c 'SELECT count(*) FROM sys_tenant;'",
    "docker exec videoreach-redis redis-cli -a redispassword ping",
    "docker exec videoreach-rabbitmq rabbitmqctl status | head -n 5"
]

for cmd in commands:
    print(f"\n>>> {cmd}")
    stdin, stdout, stderr = ssh.exec_command(cmd)
    out = stdout.read().decode('utf-8', 'replace')
    err = stderr.read().decode('utf-8', 'replace')
    if out:
        print(out.strip())
    if err:
        print(f"[stderr] {err.strip()}")

ssh.close()
