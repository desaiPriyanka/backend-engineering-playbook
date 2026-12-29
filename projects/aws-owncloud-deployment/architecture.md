# Architecture and traffic flow

## Implemented topology

The submitted project report documents this logical topology:

```mermaid
flowchart TB
    U[User / Browser] --> IGW[Internet Gateway]
    subgraph VPC[Custom AWS VPC]
      subgraph PUB[Public subnet]
        APP[EC2 instance<br/>Apache + PHP + ownCloud]
        NAT[NAT Gateway]
      end
      subgraph PRIV[Private subnet]
        DB[EC2 instance<br/>MySQL database]
      end
      APP -->|Application database connection| DB
      PRIV -. outbound internet access .-> NAT
    end
    IGW --> APP
```

The submitted architecture material also depicts an S3 bucket. However, the implementation screenshots and report text do not verify a working ownCloud-to-S3 integration, so that integration is intentionally excluded from the implemented topology above.

## Main components

| Component | Role in the assignment |
|---|---|
| VPC | Isolated network boundary for the deployment |
| Public subnet | Hosts the ownCloud application EC2 instance |
| Private subnet | Hosts the MySQL EC2 instance |
| Internet Gateway | Provides internet connectivity for resources with suitable public routing |
| NAT Gateway | Provides outbound internet access for private-subnet resources without making them directly internet-addressable |
| Application security group | Controls allowed inbound/outbound traffic for the ownCloud instance |
| Database security group | Restricts database access to the application-side network/source |
| EC2 | Compute for the application and database hosts |

## Request and database flow

1. A user accesses the ownCloud web application through the public-facing application instance.
2. Apache serves the ownCloud application and its PHP runtime.
3. ownCloud connects to the MySQL database hosted on the separate private EC2 instance.
4. The database is not intended to accept direct public internet connections; access is controlled by its security-group rules and private network path.
5. The NAT Gateway supports outbound connectivity from the private subnet where routing is configured to use it. It does not allow unsolicited inbound internet connections to the private instance.

## Security considerations

- Keep the database instance in a private subnet with no public IP.
- Allow the MySQL port only from the application security group, rather than broadly from the internet.
- Restrict administrative access to a controlled path.
- Keep operating-system and application packages patched.
- Avoid storing credentials in source code, screenshots or documentation.
- Use TLS for user-facing access and protect data at rest and in transit.

## What was not demonstrated

The assignment evidence does not show a load balancer, multi-AZ application/database deployment, Auto Scaling Group, tested disaster recovery, centralised monitoring or infrastructure-as-code. These are production improvements, not claims about the submitted implementation.
