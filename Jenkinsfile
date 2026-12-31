pipeline {
    agent any

    environment {
        AWS_REGION     = 'ap-south-1'
        AWS_ACCOUNT_ID = '123456789012'          // <-- change to your AWS account id
        ECR_REPO       = 'estatehub'
        EKS_CLUSTER    = 'estatehub-cluster'
        IMAGE_TAG      = "${env.BUILD_NUMBER}"
        ECR_URI        = "${AWS_ACCOUNT_ID}.dkr.ecr.${AWS_REGION}.amazonaws.com/${ECR_REPO}"
    }

    tools { maven 'Maven3' }                      // Manage Jenkins > Tools > Maven installation named Maven3

    stages {
        stage('Checkout') {
            steps { checkout scm }
        }
        stage('Build & Test') {
            steps { sh 'mvn -B clean package' }
        }
        stage('Docker Build') {
            steps { sh 'docker build -t ${ECR_REPO}:${IMAGE_TAG} .' }
        }
        stage('Push to ECR') {
            steps {
                withCredentials([[$class: 'AmazonWebServicesCredentialsBinding', credentialsId: 'aws-creds']]) {
                    sh '''
                      aws ecr get-login-password --region $AWS_REGION | \
                        docker login --username AWS --password-stdin $AWS_ACCOUNT_ID.dkr.ecr.$AWS_REGION.amazonaws.com
                      docker tag ${ECR_REPO}:${IMAGE_TAG} ${ECR_URI}:${IMAGE_TAG}
                      docker tag ${ECR_REPO}:${IMAGE_TAG} ${ECR_URI}:latest
                      docker push ${ECR_URI}:${IMAGE_TAG}
                      docker push ${ECR_URI}:latest
                    '''
                }
            }
        }
        stage('Deploy to Kubernetes (EKS)') {
            steps {
                withCredentials([[$class: 'AmazonWebServicesCredentialsBinding', credentialsId: 'aws-creds']]) {
                    sh '''
                      aws eks update-kubeconfig --region $AWS_REGION --name $EKS_CLUSTER
                      kubectl apply -f k8s/namespace.yaml
                      kubectl apply -f k8s/mysql.yaml
                      sed "s|IMAGE_PLACEHOLDER|${ECR_URI}:${IMAGE_TAG}|g" k8s/deployment.yaml | kubectl apply -f -
                      kubectl apply -f k8s/service.yaml
                      kubectl -n estatehub rollout status deployment/estatehub --timeout=180s
                    '''
                }
            }
        }
    }
    post {
        success { echo 'EstateHub deployed successfully' }
        failure { echo 'Pipeline failed' }
    }
}
