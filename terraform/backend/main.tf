# Configure the bucket and DynamoDB table before initializing an environment.
terraform {
  backend "s3" {}
}
