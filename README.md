# InvestorHub

InvestorHub is an enterprise investor CRM and marketing automation portfolio project for managing investors, leads, onboarding, campaigns, consent, and communication activity.

## Technology

- Angular, TypeScript, Angular Material
- Java 21, Spring Boot 3, Spring Security, Spring Data JPA
- PostgreSQL and Flyway
- Docker and Docker Compose
- GitHub Actions, Jenkins, SonarQube, Trivy
- AWS EKS, ECR, RDS, Secrets Manager, CloudWatch
- Azure AKS as a secondary deployment target
- Terraform, Helm, Prometheus, and Grafana

## Repository Structure

```text
backend/                    Spring Boot application
frontend/                   Angular application
docker/                     Container and Compose configuration
terraform/                  AWS infrastructure modules and environments
helm/                       InvestorHub Helm chart
kubernetes/                 Kubernetes overlays and security policies
monitoring/                 Prometheus, Grafana, and CloudWatch configuration
.github/workflows/          GitHub Actions CI workflows
docs/                       Architecture, deployment, API, testing, and security docs
scripts/                    Local automation and validation scripts
e2e/                        End-to-end test assets
```

## Implementation Status

- [x] Phase 1 - Requirements, architecture, and repository structure
- [x] Phase 2 - Spring Boot backend and PostgreSQL
- [x] Phase 3 - Spring Security and JWT
- [x] Phase 4 - Angular frontend
- [x] Phase 5 - Investor CRM and onboarding
- [x] Phase 6 - Marketing automation and integrations
- [x] Phase 7 - Docker and local development
- [x] Phase 8 - GitHub Actions CI
- [x] Phase 9 - Jenkins CD
- [x] Phase 10 - Terraform AWS infrastructure
- [x] Phase 11 - Kubernetes and EKS deployment
- [x] Phase 12 - Monitoring and logging
- [x] Phase 13 - Security and end-to-end testing
- [x] Phase 14 - Azure AKS deployment
- [x] Phase 15 - Portfolio documentation and demo preparation

See [implementation-checklist.md](docs/implementation-checklist.md) for completion criteria.

## Local Development Prerequisites

Install these tools before beginning application implementation:

| Tool | Required version |
|---|---|
| Java JDK | 21 |
| Maven | 3.9+ |
| Node.js | 20 LTS or supported Angular LTS |
| npm | Bundled with Node.js |
| Angular CLI | Matched to the Angular project version |
| PostgreSQL | 16 recommended |
| Docker Desktop or Docker Engine | Recent stable release with Compose v2 |
| Git | Current stable release |
| Terraform | 1.8+ |
| kubectl | Compatible with the target Kubernetes version |
| Helm | 3.14+ |

Optional tools:

- AWS CLI v2
- Azure CLI
- Jenkins
- Trivy
- SonarScanner or SonarQube

## Quick Start

Copy `.env.example` to `.env`, then start PostgreSQL, the Spring Boot API, and Angular Nginx frontend:

```powershell
docker compose up --build
```

Open:

- Frontend: http://localhost:4200
- Backend health: http://localhost:8080/actuator/health
- Swagger: http://localhost:8080/swagger-ui.html

Run backend tests:

```powershell
$env:JAVA_HOME="C:\Users\mudda\AppData\Local\jdks\jdk-21.0.10"
mvn -f backend/pom.xml test
```

Build Angular:

```powershell
Set-Location frontend
npm run build
```

## Phase 1 Outcome

Phase 1 defines the system boundaries and implementation approach only. Application source code, infrastructure, and deployment configuration will be added in subsequent approved phases.

