# Troubleshooting

## Docker Compose Backend Exits

Inspect logs:

```powershell
docker compose logs backend
docker compose logs postgres
```

Confirm PostgreSQL is healthy and Flyway migrations are complete before restarting:

```powershell
docker compose restart backend
```

## Angular Cannot Reach the API

- Development API URL must be `http://localhost:8080`.
- Production Nginx must proxy `/api/` to the backend service.
- Confirm CORS origin configuration.

## JWT Rejected

- Re-register or log in again after a JWT secret change.
- Confirm `Authorization: Bearer <accessToken>` is attached.
- Verify system clock synchronization.

## Helm Pod Not Ready

```powershell
kubectl describe pod -n investorhub <pod-name>
kubectl logs -n investorhub <pod-name>
kubectl get events -n investorhub --sort-by=.lastTimestamp
```

## Terraform Validation

```powershell
terraform fmt -check -recursive terraform
terraform -chdir=terraform/environments/dev validate
```
