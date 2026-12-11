provider "aws" {
  region = var.aws_region

  default_tags {
    tags = {
      Project     = "InvestorHub"
      Environment = var.environment
      ManagedBy   = "Terraform"
    }
  }
}
