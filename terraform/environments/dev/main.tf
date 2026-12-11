terraform {
  required_providers {
    aws = {
      source  = "hashicorp/aws"
      version = "~> 5.80"
    }
  }
}

locals {
  name = "investorhub-${var.environment}"
  tags = {
    Project     = "InvestorHub"
    Environment = var.environment
  }
}

module "vpc" {
  source   = "../../modules/vpc"
  name     = local.name
  vpc_cidr = "10.0.0.0/16"
  az_count = 2
  tags     = local.tags
}

module "security" {
  source = "../../modules/security"
  name   = local.name
  vpc_id = module.vpc.vpc_id
  tags   = local.tags
}

module "eks" {
  source                  = "../../modules/eks"
  name                    = local.name
  application_subnet_ids  = module.vpc.application_subnet_ids
  desired_nodes           = 2
  min_nodes               = 1
  max_nodes               = 4
  public_cluster_endpoint = false
  tags                    = local.tags
}

module "rds" {
  source                        = "../../modules/rds"
  name                          = local.name
  vpc_id                        = module.vpc.vpc_id
  database_subnet_ids           = module.vpc.database_subnet_ids
  application_security_group_id = module.security.application_security_group_id
  skip_final_snapshot           = true
  deletion_protection           = false
  tags                          = local.tags
}

module "ecr" {
  source = "../../modules/ecr"
  name   = "investorhub"
}

module "iam" {
  source = "../../modules/iam"
  name   = local.name
  region = var.aws_region
  tags   = local.tags
}

module "monitoring" {
  source = "../../modules/monitoring"
  name   = local.name
  tags   = local.tags
}
