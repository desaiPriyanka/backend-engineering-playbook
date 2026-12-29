# Lessons learned and production considerations

## Lessons recorded during the project

### OpenSearch permissions and IAM role mapping

Creating an OpenSearch domain is only part of the work. The calling Lambda execution role, domain access policy, network path and OpenSearch fine-grained access-control mapping must agree. A function can have an IAM role and still be denied by domain-level or fine-grained permissions.

### VPC versus public domain connectivity

A VPC-based OpenSearch domain requires the caller to have a valid network path into the VPC. A Lambda function's VPC configuration, subnet routes, security groups and domain security-group rules all matter. Public and VPC domain configurations have different connectivity and exposure trade-offs.

### CloudWatch as a debugging tool

Inspecting each Lambda's CloudWatch log group helps identify which stage failed: event delivery, PDF parsing, S3 write, OpenSearch authentication, indexing or query execution. Logs should include enough context to trace a document across stages without logging sensitive content.

### Validate extracted content

A PDF may contain no extractable text, be encrypted, be malformed or contain scanned images rather than a text layer. The pipeline should validate extraction output and report a clear processing status rather than indexing empty or misleading content.

## Production engineering improvements

| Area | Improvement |
|---|---|
| Duplicate events | Make each stage idempotent; use stable source/document IDs |
| Retries | Configure bounded retries and a failure destination or DLQ |
| Large documents | Consider payload limits, streaming/chunking and asynchronous processing |
| Scanned PDFs | Add OCR only where the document corpus requires it |
| Re-indexing | Define versioning, replacement and deletion behaviour |
| Search relevance | Define mappings, analyzers, query strategy and relevance tests |
| Security | Use least-privilege IAM, FGAC roles, private networking and API authorization |
| Observability | Add correlation IDs, structured logs, metrics and alarms |
| Operations | Add reprocessing tools, runbooks, snapshots and restore tests |
| Delivery | Add tests and a repeatable IaC/CI/CD pipeline after validating the deployment |

## Interview questions to prepare

1. Why use S3 events and Lambda for document ingestion?
2. What happens if the same S3 event is delivered twice?
3. How would you make indexing idempotent?
4. What happens if PDF extraction succeeds but the OpenSearch indexing step fails?
5. How would you retry a failed document without re-uploading it?
6. How do IAM policies, domain access policies and OpenSearch FGAC work together?
7. What changes when the OpenSearch domain is deployed inside a VPC?
8. How would you handle a large PDF or a scanned PDF?
9. How would you design mappings and analyzers for full-text search?
10. How would you monitor failures and measure ingestion/search latency?

## Accurate project description

> Built an academic serverless PDF-search workflow on AWS. PDF uploads to Amazon S3 triggered a Lambda function to extract text, which was stored in an intermediate S3 bucket and processed by another Lambda function for indexing in Amazon OpenSearch Service. Exposed search functionality through API Gateway and Lambda integrations. Configured IAM/OpenSearch access and used CloudWatch logs to troubleshoot processing and connectivity issues. Demonstrated successful indexing and retrieval of sample PDF content.

Keep the academic nature of the project explicit. Do not describe the assignment's proposed CI/CD pipeline as implemented unless you have separate evidence that it was completed and tested.
