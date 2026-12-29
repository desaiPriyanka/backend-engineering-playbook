# AWS ownCloud File-Sharing Deployment (Academic Project)

> **Project type:** Academic cloud-computing assignment  
> **Platform:** Amazon Web Services (AWS)  
> **Application:** ownCloud  
> **Database:** MySQL  
> **Status:** Implemented as a learning project; not a production deployment.

## Overview

This project deployed an ownCloud file-sharing application on AWS to explore how an organisation can retain more control over its file-sharing environment than when employees use unmanaged consumer file-sharing services.

The implementation used a custom Amazon VPC with separate public and private subnets. The ownCloud application ran on an EC2 instance in the public subnet, while MySQL ran on a separate EC2 instance in the private subnet. Network access was controlled using security groups.

## What I implemented

- Created a custom VPC and public/private subnets.
- Configured route tables and an Internet Gateway for public-subnet connectivity.
- Configured a NAT Gateway for outbound connectivity from the private subnet.
- Created separate security groups for the application and database instances.
- Launched an EC2 instance for ownCloud in the public subnet.
- Launched a separate EC2 instance for MySQL in the private subnet.
- Installed and configured MySQL and created the application database.
- Installed ownCloud with its required web-server/runtime components and connected it to MySQL.
- Verified that the ownCloud web interface was reachable and that login/setup completed.
- Cleaned up the lab resources after implementation to avoid ongoing cloud charges.

## Architecture

See [architecture.md](architecture.md) for the documented topology, traffic flow, security boundaries and limitations.

## Troubleshooting and lessons

See [lessons-learned.md](lessons-learned.md) for the issues encountered and the production improvements that would be needed.

## Scope and honest limitations

This was a hands-on academic deployment, not a production-grade, highly available service.

- The submitted evidence shows a single application EC2 instance and a separate database EC2 instance.
- The report documents the ownCloud installation and successful web-interface access.
- The architecture material depicts an S3 bucket, but the submitted implementation evidence does not establish a completed S3 integration. S3 is therefore not claimed as an implemented feature here.
- Multi-AZ availability, automated scaling, load balancing, infrastructure-as-code, centralised monitoring, backup/restore testing and a production secrets-management design were not demonstrated in the submission.
- The deployment should not be described as having served real enterprise users or production workloads.

## What I would improve for production

1. Use Amazon RDS for MySQL with Multi-AZ deployment, automated backups and tested restore procedures.
2. Place application instances behind an Application Load Balancer and deploy across multiple Availability Zones.
3. Use an Auto Scaling Group and immutable, repeatable instance configuration.
4. Store credentials in AWS Secrets Manager and use narrowly scoped IAM roles.
5. Use private connectivity, TLS, restricted ingress rules and a hardened administrative access path (for example, AWS Systems Manager Session Manager).
6. Add CloudWatch metrics, logs, alarms and operational dashboards.
7. Define deployment and infrastructure using Terraform or AWS CDK, with CI/CD and rollback procedures.
8. Evaluate S3 as object storage only after designing and validating the ownCloud storage integration, access controls and backup strategy.

## Interview positioning

Describe this as an **academic AWS infrastructure deployment** that gave hands-on exposure to VPC networking, EC2, Linux administration, MySQL setup, security groups and application/database separation. Be clear about what was implemented versus what you would add for production.

## Evidence

The original project report contains architecture and implementation screenshots. Before publishing screenshots, redact account identifiers, public IP addresses, usernames, resource IDs and any other environment-specific details. Do not publish the proprietary assignment brief.
