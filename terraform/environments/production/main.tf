terraform {
  required_providers {
    aws = {
      source  = "hashicorp/aws"
      version = "~> 5.80"
    }
  }
}

variable "aws_region" {
  type    = string
  default = "us-east-1"
}

variable "environment" {
  type    = string
  default = "production"
}

provider "aws" {
  region = var.aws_region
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
  vpc_cidr = "10.2.0.0/16"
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
  source                 = "../../modules/eks"
  name                   = local.name
  application_subnet_ids = module.vpc.application_subnet_ids
  desired_nodes          = 3
  min_nodes              = 2
  max_nodes              = 6
  tags                   = local.tags
}

module "rds" {
  source                        = "../../modules/rds"
  name                          = local.name
  vpc_id                        = module.vpc.vpc_id
  database_subnet_ids           = module.vpc.database_subnet_ids
  application_security_group_id = module.security.application_security_group_id
  instance_class                = "db.t3.small"
  backup_retention_days         = 30
  deletion_protection           = true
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
  source            = "../../modules/monitoring"
  name              = local.name
  retention_in_days = 90
  tags              = local.tags
}
