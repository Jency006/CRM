# AWS Deployment Guide

## Prerequisites

- AWS account and credentials with approved infrastructure permissions
- Terraform 1.8+
- AWS CLI v2
- kubectl and Helm 3
- GitHub OIDC IAM role

## 1. Create Remote State

Create an encrypted S3 bucket and DynamoDB lock table, then copy the example backend settings:

```powershell
terraform -chdir=terraform/environments/dev init -backend-config=../../backend/backend.example.hcl
terraform -chdir=terraform/environments/dev plan
terraform -chdir=terraform/environments/dev apply
```

Use separate S3 keys for dev, staging, and production.

## 2. Connect to EKS

```powershell
aws eks update-kubeconfig --region us-east-1 --name investorhub-dev
kubectl get nodes
```

## 3. Configure Secrets

Store database credentials and JWT secret in AWS Secrets Manager. External Secrets Operator must have an IAM role permitted to read the `investorhub/dev/application` secret.

## 4. Deploy with Helm

```powershell
helm upgrade --install investorhub helm/investorhub `
  --namespace investorhub --create-namespace `
  --set ecrRegistry=<ACCOUNT>.dkr.ecr.us-east-1.amazonaws.com `
  --set imageTag=<GIT_SHA>
```

## 5. Verify

```powershell
kubectl rollout status deployment/investorhub-backend -n investorhub
kubectl get pods -n investorhub
kubectl get ingress -n investorhub
```
