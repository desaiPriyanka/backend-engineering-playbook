# Lessons learned and production considerations

## Issues and observations recorded during implementation

### 1. MySQL configuration accuracy

A small configuration error, such as a missing `[mysqld]` section header in the MySQL configuration file, can prevent the database service from starting correctly. Validate configuration changes and inspect service logs before assuming the application is at fault.

### 2. MySQL host-based access control

MySQL account permissions include both the username and the allowed host. A user such as `'app_user'@'10.0.2.%'` is not equivalent to an unrestricted user. The host pattern must match the actual source address used by the application.

### 3. Network path and database reachability

A private database subnet improves isolation, but connectivity still depends on correct subnet routing, security-group rules and database listener configuration. A correct private IP alone does not guarantee that the application can connect.

### 4. Administrative access to private resources

A bastion host can provide a controlled jump path into a private subnet. For a modern AWS deployment, I would also evaluate AWS Systems Manager Session Manager to reduce the need to expose SSH access.

### 5. Security groups

Security groups act as stateful virtual firewalls. Rules should allow only the required protocols, ports and sources. For example, database ingress should be limited to the application tier rather than opened to all IP addresses.

## Production improvements

| Concern | Improvement |
|---|---|
| Single-instance failure | Deploy across multiple Availability Zones behind an Application Load Balancer |
| Database operations | Use Amazon RDS for MySQL with automated backups and Multi-AZ where required |
| Credentials | Use AWS Secrets Manager and IAM roles; do not embed secrets in files |
| Admin access | Prefer Systems Manager Session Manager with least-privilege IAM |
| Monitoring | Add CloudWatch logs, metrics, alarms and dashboards |
| Deployment repeatability | Use Terraform or AWS CDK and a CI/CD pipeline |
| Recovery | Define RPO/RTO targets and test backup restoration |
| Security | Enforce TLS, patching, encryption and narrowly scoped network rules |

## Interview questions to prepare

1. Why was the database placed in a private subnet?
2. How does the application instance connect to MySQL?
3. What does a NAT Gateway do, and how is it different from an Internet Gateway?
4. How are security groups different from network ACLs?
5. What happens if the application EC2 instance fails?
6. How would you make the database highly available?
7. How would you store and rotate database credentials?
8. How would you troubleshoot a connection timeout versus an authentication failure?

## How to describe this project

A concise and accurate description:

> As part of an academic cloud-computing project, I deployed an ownCloud file-sharing application on AWS using a custom VPC with public and private subnets. I hosted the application on EC2, configured a separate MySQL EC2 instance in the private subnet, set up routing and security groups, and troubleshot database configuration and connectivity. The exercise gave me practical exposure to AWS networking, Linux administration and application/database separation. I would extend the design for production with managed database services, multi-AZ deployment, monitoring, infrastructure-as-code and tested recovery procedures.

Be explicit that this was an academic implementation and distinguish the completed work from proposed production improvements.
