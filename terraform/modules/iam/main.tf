resource "aws_iam_policy" "secrets_read" {
  name = "${var.name}-secrets-read"
  policy = jsonencode({
    Version = "2012-10-17"
    Statement = [{
      Effect = "Allow"
      Action = [
        "secretsmanager:GetSecretValue",
        "secretsmanager:DescribeSecret"
      ]
      Resource = "arn:${data.aws_partition.current.partition}:secretsmanager:${var.region}:${data.aws_caller_identity.current.account_id}:secret:${var.name}/*"
    }]
  })
}

data "aws_partition" "current" {}
data "aws_caller_identity" "current" {}

resource "aws_secretsmanager_secret" "application" {
  name                    = "${var.name}/application"
  recovery_window_in_days = 7
  kms_key_id              = var.kms_key_id
  tags                    = var.tags
}
