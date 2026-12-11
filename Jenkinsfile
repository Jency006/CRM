pipeline {
    agent any

    parameters {
        string(name: 'IMAGE_TAG', defaultValue: '', description: 'Immutable ECR image tag (GitHub commit SHA)')
        choice(name: 'ENVIRONMENT', choices: ['dev', 'staging', 'production'], description: 'Deployment environment')
    }

    environment {
        AWS_REGION = 'us-east-1'
        EKS_CLUSTER = 'investorhub-${ENVIRONMENT}'
        HELM_RELEASE = "investorhub-${ENVIRONMENT}"
        HELM_NAMESPACE = 'investorhub'
    }

    options {
        timestamps()
        disableConcurrentBuilds()
    }

    stages {
        stage('Validate Approval and Inputs') {
            steps {
                script {
                    if (!params.IMAGE_TAG?.trim()) {
                        error('IMAGE_TAG is required')
                    }
                    if (!(params.IMAGE_TAG ==~ /^[a-fA-F0-9]{7,64}$/)) {
                        error('IMAGE_TAG must be an immutable Git commit SHA')
                    }
                    if (params.ENVIRONMENT == 'production') {
                        input message: 'Approve InvestorHub production deployment?',
                            submitterParameter: 'APPROVER'
                    }
                }
            }
        }

        stage('Checkout Deployment Repository') {
            steps {
                checkout scm
            }
        }

        stage('Validate Helm Configuration') {
            steps {
                sh 'helm lint helm/investorhub'
                sh 'helm template ${HELM_RELEASE} helm/investorhub -f helm/investorhub/values.yaml -f helm/investorhub/values-${ENVIRONMENT}.yaml'
            }
        }

        stage('Connect to EKS') {
            steps {
                sh 'aws eks update-kubeconfig --region ${AWS_REGION} --name ${EKS_CLUSTER}'
                sh 'kubectl cluster-info'
            }
        }

        stage('Deploy Helm Release') {
            steps {
                sh '''
                    helm upgrade --install ${HELM_RELEASE} helm/investorhub \
                      --namespace ${HELM_NAMESPACE} --create-namespace \
                      -f helm/investorhub/values.yaml \
                      -f helm/investorhub/values-${ENVIRONMENT}.yaml \
                      --set imageTag=${IMAGE_TAG} \
                      --wait --timeout 10m
                '''
            }
        }

        stage('Verify Rollout and Health') {
            steps {
                sh 'kubectl rollout status deployment/${HELM_RELEASE}-backend -n ${HELM_NAMESPACE} --timeout=5m'
                sh 'kubectl rollout status deployment/${HELM_RELEASE}-frontend -n ${HELM_NAMESPACE} --timeout=5m'
                sh 'kubectl get pods,deployments,services -n ${HELM_NAMESPACE}'
                sh 'kubectl run smoke-${BUILD_NUMBER} --rm -i --restart=Never --image=curlimages/curl:8.10.1 -n ${HELM_NAMESPACE} -- curl --fail --retry 10 --retry-delay 3 http://${HELM_RELEASE}-backend:8080/actuator/health'
            }
        }
    }

    post {
        failure {
            script {
                sh '''
                    helm rollback ${HELM_RELEASE} 0 --namespace ${HELM_NAMESPACE} --wait --timeout 10m || true
                '''
            }
        }
        success {
            echo "InvestorHub ${ENVIRONMENT} deployment ${IMAGE_TAG} succeeded"
        }
    }
}
