output "cluster_name" { value = module.eks.cluster_name }
output "cluster_endpoint" { value = module.eks.cluster_endpoint }
output "database_endpoint" { value = module.rds.endpoint }
output "backend_repository_url" { value = module.ecr.backend_repository_url }
output "frontend_repository_url" { value = module.ecr.frontend_repository_url }
