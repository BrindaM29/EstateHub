#!/bin/bash
# Requires: aws cli (configured), eksctl, kubectl
set -e
REGION=ap-south-1
CLUSTER=estatehub-cluster
ACCOUNT_ID=$(aws sts get-caller-identity --query Account --output text)

aws ecr create-repository --repository-name estatehub --region $REGION || true
eksctl create cluster --name $CLUSTER --region $REGION --nodes 2 --node-type t3.medium
aws ecr get-login-password --region $REGION | docker login --username AWS --password-stdin $ACCOUNT_ID.dkr.ecr.$REGION.amazonaws.com
docker build -t estatehub .
docker tag estatehub:latest $ACCOUNT_ID.dkr.ecr.$REGION.amazonaws.com/estatehub:latest
docker push $ACCOUNT_ID.dkr.ecr.$REGION.amazonaws.com/estatehub:latest
kubectl apply -f k8s/namespace.yaml
kubectl apply -f k8s/mysql.yaml
sed "s|IMAGE_PLACEHOLDER|$ACCOUNT_ID.dkr.ecr.$REGION.amazonaws.com/estatehub:latest|g" k8s/deployment.yaml | kubectl apply -f -
kubectl apply -f k8s/service.yaml
kubectl -n estatehub get svc estatehub-service
