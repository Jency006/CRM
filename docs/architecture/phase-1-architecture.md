# Phase 1 Architecture

## 1. System Context

InvestorHub separates browser-facing functionality from a Spring Boot REST API and persistent PostgreSQL data.

```text
User / Sales Representative / Administrator
                 |
                 v
        Angular 21+ SPA
                 |
          HTTPS / REST
                 |
          Spring Boot API
        +----------------+
        | Authentication |
        | CRM / Leads    |
        | Onboarding     |
        | Automation     |
        | Dashboard      |
        +----------------+
                 |
         Spring Data JPA
                 |
          PostgreSQL

        Automation side effects
                 |
       Email | SMS | Telegram | Discord
```

## 2. Logical Components

### Frontend

The Angular application is organized into feature areas with shared and core services:

- `core`: authentication state, HTTP interceptors, route guards, and API services
- `shared`: reusable components and pipes
- `auth`: login, registration, and token handling
- `dashboard`: aggregate portfolio metrics and recent activity
- `investors`: investor CRUD and assignment workflows
- `leads`: lead CRUD, filtering, assignment, and conversion
- `onboarding`: application and document review workflows
- `campaigns`: campaign configuration and execution visibility
- `settings`: communication preferences and platform configuration

### Backend

The backend is a modular Spring Boot application under `com.investorhub`:

- `config`: application and integration configuration
- `security`: JWT filters, authorization rules, and security configuration
- `auth`: registration, login, refresh, and logout contracts
- `user`: users, roles, and assignments
- `investor`: investor profiles and status
- `lead`: lead capture and conversion
- `onboarding`: applications, documents, approvals, and audit
- `campaign`: campaign definitions, recipients, and scheduling
- `notification`: message execution, retries, and event handling
- `integration`: replaceable email, SMS, Telegram, and Discord adapters
- `audit`: immutable activity and security events
- `dashboard`: dashboard views and aggregate data
- `exception`: centralized API error handling
- `common`: shared DTO, validation, utility, and pagination types

### Data

PostgreSQL is the system of record. Flyway owns schema evolution. JPA entities use explicit mappings and database constraints. Sensitive values are encrypted or managed externally; passwords use BCrypt.

## 3. Authentication and Authorization

- Access and refresh JWTs with short-lived access tokens
- BCrypt password hashing
- ADMIN, SALES, and INVESTOR roles
- Route guards in Angular
- Controller and method-level authorization in Spring Security
- CORS restricted to configured frontend origins
- Global exception handling that does not expose credentials or internals

## 4. Marketing Event Architecture

A lead registration creates a durable application event. The automation service:

1. Stores the lead transactionally.
2. Publishes or records a lead-created event.
3. Evaluates matching campaign rules.
4. Checks recipient consent and suppression.
5. Calls an interchangeable notification adapter.
6. Records status, provider response, and retry state.
7. Applies safe retry behavior for recoverable failures.
8. Prevents duplicate execution with event and recipient identifiers.

Integrations remain disabled or sandboxed until explicitly configured.

## 5. Local Deployment

Docker Compose runs PostgreSQL, the Spring Boot API, and the Angular frontend. Backend and frontend environment variables are supplied outside source control.

## 6. AWS Target Architecture

```text
Internet
   |
AWS Application Load Balancer
   |
EKS private worker nodes
   +-- Angular Service
   +-- Spring Boot Service
   |
RDS PostgreSQL (private subnets)

ECR stores immutable application images.
Secrets Manager stores application secrets.
CloudWatch receives platform and application telemetry.
Prometheus and Grafana run inside Kubernetes.
External Secrets Operator synchronizes approved Secrets Manager values.
```

The VPC uses public subnets for load balancers and NAT connectivity, private application subnets for EKS nodes and workloads, and private database subnets for RDS.

## 7. Azure Secondary Architecture

Azure AKS and Azure Database for PostgreSQL provide a deployable alternative. Azure Container Registry stores images and Azure Key Vault stores secrets. Kubernetes manifests remain reusable across cloud targets through environment-specific values.

## 8. CI/CD Boundary

- GitHub Actions: CI, test, analysis, scan, and immutable image publication
- Jenkins: approval, Helm deployment, rollout verification, smoke testing, and rollback
- Deployments use immutable image tags, not mutable `latest` tags
- AWS authentication uses GitHub OIDC rather than stored access keys

## 9. Cross-Cutting Concerns

- Bean Validation and DTO boundaries
- Pagination and sorting
- Structured logging and correlation identifiers
- Flyway migrations
- Audit logs
- Health, readiness, and liveness endpoints
- Resource limits and pod disruption controls
- Network policies
- Least-privilege IAM and Kubernetes service accounts
- Synthetic data only in portfolio environments

