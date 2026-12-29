# Backend Engineering Playbook

A practical collection of backend engineering concepts, Java examples, cloud projects, architecture notes and production-oriented design exercises.

## Cloud projects

These two academic AWS projects document hands-on implementation and learning. They are presented separately from professional production experience.

### 1. [Serverless PDF Search Engine on AWS](projects/aws-serverless-pdf-search/README.md)

An event-driven document ingestion and search workflow using Amazon S3, AWS Lambda, Amazon OpenSearch Service, API Gateway, IAM and CloudWatch.

- [Architecture and processing flow](projects/aws-serverless-pdf-search/architecture.md)
- [Lessons learned and production considerations](projects/aws-serverless-pdf-search/lessons-learned.md)

### 2. [ownCloud File-Sharing Deployment on AWS](projects/aws-owncloud-deployment/README.md)

An ownCloud deployment using a custom VPC, public and private subnets, EC2, NAT Gateway, security groups and a separate MySQL host.

- [Architecture and traffic flow](projects/aws-owncloud-deployment/architecture.md)
- [Lessons learned and production considerations](projects/aws-owncloud-deployment/lessons-learned.md)

## Engineering exercises

See the Java exercises under `com/priyanka/assignments`.

## Project positioning

The cloud deployments above were completed as academic hands-on projects. Documentation distinguishes implemented features from proposed production improvements; they are not represented as professional production deployments.
