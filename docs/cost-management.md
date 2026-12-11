# Cost Management

## Local Development

Prefer Docker Compose for daily development and stop the stack when not in use:

```powershell
docker compose down
```

## AWS

- Use dev scale values and `db.t3.micro` for non-production.
- Stop or destroy dev/staging environments when unused.
- Set RDS backup retention according to environment.
- Use ECR lifecycle rules to expire old image versions.
- Monitor NAT Gateway, EKS control plane, EBS, RDS, ALB, and log retention charges.
- Use CloudWatch retention limits instead of indefinite log storage.

## Azure

- Use dev AKS node counts and B-series PostgreSQL.
- Start/stop AKS node pools or destroy dev infrastructure after demonstrations.
- Monitor ACR storage and PostgreSQL backup usage.
- Remove unneeded public IP and load balancer resources.
