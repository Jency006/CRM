output "application_secret_arn" { value = aws_secretsmanager_secret.application.arn }
output "secrets_read_policy_arn" { value = aws_iam_policy.secrets_read.arn }
