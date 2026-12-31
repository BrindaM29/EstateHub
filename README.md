# EstateHub - Real Estate Management System
Java 17 + Spring Boot + Thymeleaf + JPA | Docker | Jenkins | Kubernetes | AWS (EC2 / ECR / EKS)

## Run locally (no DB needed, uses H2)
    mvn spring-boot:run          # http://localhost:8080

## Docker (app + MySQL)
    docker compose up --build    # http://localhost:8080

## Kubernetes (local: minikube / Docker Desktop)
    docker build -t estatehub:latest .
    kubectl apply -f k8s/namespace.yaml -f k8s/mysql.yaml
    sed "s|IMAGE_PLACEHOLDER|estatehub:latest|g" k8s/deployment.yaml | kubectl apply -f -
    kubectl apply -f k8s/service.yaml
    kubectl -n estatehub port-forward svc/estatehub-service 8080:80

## AWS
    aws/deploy-ec2.sh   (EC2 + docker compose)    |   aws/eks-create.sh (ECR + EKS)
## Jenkins
    Create a Pipeline job from SCM -> uses Jenkinsfile. Add credential id `aws-creds`.
