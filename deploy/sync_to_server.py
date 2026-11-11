import os
import sys
import paramiko

# 确保在 Windows 控制台输出 utf-8
if sys.platform == "win32":
    import io
    sys.stdout = io.TextIOWrapper(sys.stdout.buffer, encoding='utf-8', errors='replace')
    sys.stderr = io.TextIOWrapper(sys.stderr.buffer, encoding='utf-8', errors='replace')

SERVER_HOST = "158.101.153.188"
SERVER_PORT = 22
SERVER_USER = "ubuntu"
KEY_FILE = os.path.abspath(".ssh/ssh-key-2026-07-17.key")

def sync():
    print(f"[*] 正在连接服务器 {SERVER_HOST}:{SERVER_PORT} ...")
    key = paramiko.RSAKey.from_private_key_file(KEY_FILE)
    ssh = paramiko.SSHClient()
    ssh.set_missing_host_key_policy(paramiko.AutoAddPolicy())
    ssh.connect(SERVER_HOST, port=SERVER_PORT, username=SERVER_USER, pkey=key, timeout=15)
    print("[+] SSH 连接成功！")

    sftp = ssh.open_sftp()
    
    remote_base = "/home/ubuntu/videoreach/deploy"

    files_to_upload = [
        ("deploy/docker-compose.yml", f"{remote_base}/docker-compose.yml"),
        ("deploy/sql/01_init_schema.sql", f"{remote_base}/sql/01_init_schema.sql"),
        ("deploy/sql/02_init_data.sql", f"{remote_base}/sql/02_init_data.sql"),
    ]

    for local_file, remote_file in files_to_upload:
        if os.path.exists(local_file):
            print(f"[*] 正在上传 {local_file} -> {remote_file}")
            sftp.put(local_file, remote_file)
            print(f"[+] 上传完成: {remote_file}")

    sftp.close()

    commands = [
        "sudo iptables -I DOCKER-USER -p tcp -m multiport --dports 5432,6379,5672,15672,9000,9001 -j ACCEPT",
        "sudo iptables -I INPUT -p tcp -m multiport --dports 5432,6379,5672,15672,9000,9001 -j ACCEPT",
        f"cd {remote_base} && docker compose up -d",
        "docker ps --filter 'name=videoreach'",
    ]

    print("\n[*] 正在远端执行启动命令...")
    for cmd in commands:
        print(f"\n>>> {cmd}")
        stdin, stdout, stderr = ssh.exec_command(cmd, timeout=300)
        out = stdout.read().decode('utf-8')
        err = stderr.read().decode('utf-8')
        if out:
            print(out.strip())
        if err:
            print(f"[stderr] {err.strip()}")

    ssh.close()
    print("\n[OK] 环境同步与容器拉起完成！")

if __name__ == "__main__":
    sync()
