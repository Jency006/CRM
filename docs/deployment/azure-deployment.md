# Azure AKS Deployment Guide

## Prerequisites

- Azure CLI
- Terraform 1.8+
- kubectl and Helm 3
- An Azure subscription with resource creation permissions

## Provision Infrastructure

Set the PostgreSQL password through a secure environment variable or secret mechanism:

```powershell
$env:TF_VAR_postgresql_administrator_password="<long-random-secret>"
terraform -chdir=terraform/azure-dev init -backend=false
terraform -chdir=terraform/azure-dev plan
terraform -chdir=terraform/azure-dev apply
```

## Connect

```powershell
az aks get-credentials --resource-group investorhub-dev-rg --name investorhub-dev-aks
kubectl get nodes
```

The resulting ACR, AKS, PostgreSQL, and Key Vault resources are environment-specific. Push immutable images to ACR and configure the Helm `ecrRegistry` value as the ACR login server.
