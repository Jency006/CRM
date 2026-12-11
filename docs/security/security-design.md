# InvestorHub Security Design

## Authentication

- BCrypt password hashes
- 15-minute access JWTs by default
- Rotating refresh tokens stored only as SHA-256 hashes
- Stateless Spring Security sessions
- JWT authentication filter

## Authorization

- ADMIN, SALES, and INVESTOR roles
- Angular route guard
- Spring Security filter and method authorization
- Protected API operations

## Transport and Secrets

- HTTPS termination at the AWS Application Load Balancer
- CORS restricted to configured origins
- JWT secret and database credentials supplied through environment or AWS Secrets Manager
- No permanent AWS access keys in GitHub Actions
- GitHub Actions uses OIDC to assume an AWS deployment role

## Data Protection

- PostgreSQL storage encryption
- Private RDS subnets and restricted security groups
- No public worker node IPs
- Flyway-managed schema
- Synthetic portfolio data

## Validation and Scanning

- Bean Validation on API DTOs
- Spring Security tests
- Maven test suite
- Trivy Docker image scans for critical and high findings
- Terraform validation
- Helm lint and render validation
