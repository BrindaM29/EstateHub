#!/bin/bash
# Run ON an Amazon Linux 2023 EC2 instance (open inbound port 8080 in the Security Group)
set -e
sudo dnf install -y docker git
sudo systemctl enable --now docker
sudo usermod -aG docker ec2-user
sudo curl -SL https://github.com/docker/compose/releases/latest/download/docker-compose-linux-x86_64 -o /usr/local/bin/docker-compose
sudo chmod +x /usr/local/bin/docker-compose
# copy the project to the server first (scp), then:
sudo docker-compose up -d --build
echo "Open http://<EC2-PUBLIC-IP>:8080"
