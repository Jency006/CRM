# InvestorHub Architecture Diagrams

## System Architecture

```mermaid
flowchart LR
    U[User / Sales / Administrator] --> F[Angular Frontend]
    F -->|HTTPS REST| B[Spring Boot API]
    B -->|JPA| P[(PostgreSQL)]
    B --> A[Lead Automation Engine]
    A --> E[Email Adapter]
    A --> S[SMS Adapter]
    A --> T[Telegram Adapter]
    A --> D[Discord Adapter]
```

## AWS Deployment

```mermaid
flowchart TB
    Internet --> ALB[AWS Application Load Balancer]
    ALB --> EKS[Amazon EKS Private Node Group]
    EKS --> API[Spring Boot Services]
    EKS --> UI[Angular Services]
    API --> RDS[(RDS PostgreSQL)]
    EKS --> ESO[External Secrets Operator]
    ESO --> SM[AWS Secrets Manager]
    EKS --> CW[CloudWatch Logs]
    EKS --> Prom[Prometheus]
    Prom --> Graf[Grafana]
```

## Database Entity Summary

```mermaid
erDiagram
    USERS ||--o{ USER_ROLES : has
    ROLES ||--o{ USER_ROLES : assigned
    USERS ||--o{ INVESTORS : represents
    USERS ||--o{ LEADS : assigned
    LEADS ||--o| INVESTORS : converts
    INVESTORS ||--o| ONBOARDING_APPLICATIONS : submits
    ONBOARDING_APPLICATIONS ||--o{ INVESTOR_DOCUMENTS : contains
    CAMPAIGNS ||--o{ CAMPAIGN_RECIPIENTS : targets
    CAMPAIGN_RECIPIENTS ||--o{ NOTIFICATION_LOGS : produces
```
