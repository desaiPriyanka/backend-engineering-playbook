# Serverless PDF Search Engine on AWS (Academic Project)

> **Project type:** Academic cloud-computing project  
> **Focus:** Event-driven document ingestion and full-text search  
> **Status:** Implemented and demonstrated in a learning environment; not a production service.

## Overview

This project implements a serverless document-ingestion and search workflow on AWS. A PDF uploaded to Amazon S3 triggers a Lambda function that extracts text. The extracted text is written to an intermediate S3 bucket, which triggers another Lambda function to index the content in Amazon OpenSearch Service. Users can submit search requests through API Gateway and Lambda-backed search handlers.

The implementation report documents successful PDF uploads, intermediate text files, an OpenSearch index/document creation response, and a search query that returned content from the indexed PDF.

## Architecture

See [architecture.md](architecture.md) for the component diagram, event flow and responsibilities.

## Implemented components

| Component | Responsibility |
|---|---|
| Amazon S3 document bucket | Stores uploaded PDF files |
| `pdftotxt` Lambda | Extracts text from uploaded PDFs using PyPDF |
| Amazon S3 intermediate bucket | Stores extracted text files |
| `upload-to-search` Lambda | Processes extracted text and indexes it in OpenSearch |
| Amazon OpenSearch Service | Stores searchable document content |
| API Gateway | Exposes the search HTTP endpoints |
| `search-gateway` Lambda | Handles the root search API route |
| `searchFunction` Lambda | Processes search requests and queries OpenSearch |
| IAM / OpenSearch FGAC | Controls service and domain access |
| CloudWatch Logs | Helps trace processing and diagnose failures |

## Evidence in the implementation report

The submitted report records:
- An OpenSearch domain created and reaching Active status with Green cluster health.
- Four Lambda functions created.
- PDF objects uploaded to the document S3 bucket and extracted text objects in the intermediate bucket.
- An OpenSearch indexing response showing a created document.
- A search request returning document content, including a summary and body field.

The report also records lessons around IAM role mapping, fine-grained access control, network connectivity, CloudWatch debugging and empty text extraction.

## Important scope boundaries

This is an academic implementation, not a production search platform.

- The report demonstrates the ingestion, indexing and query path described above.
- The original assignment brief describes a CI/CD path using GitHub, CodeBuild, CodePipeline, SAM and CloudFormation. The submitted implementation report does not clearly prove that the complete CI/CD pipeline was deployed and validated, so it is not claimed as implemented here.
- The report's screenshots show a working sample search; they do not establish production-scale throughput, latency, availability or relevance quality.
- Do not publish the original assignment PDF or screenshots containing account IDs, ARNs, public IPs, resource identifiers, usernames, endpoints or other environment-specific details.

## Production improvements I would consider

1. Use least-privilege IAM policies and a deliberate OpenSearch fine-grained access-control role mapping; avoid broad administrative roles for application functions.
2. Add idempotency and duplicate-event handling because S3 event notifications can be delivered more than once.
3. Handle large PDFs, encrypted/corrupt files, scanned documents and empty extraction results explicitly; add OCR only if required.
4. Add retry policies, dead-letter queues or failure destinations, and a documented reprocessing mechanism.
5. Make indexing deterministic with stable document IDs and define update/delete behaviour when source PDFs change.
6. Add structured logs, correlation IDs, CloudWatch metrics and alarms for failures, throttles, duration and processing backlog.
7. Secure API Gateway with authentication/authorization, throttling, request validation and TLS.
8. Review OpenSearch sizing, shard strategy, index mappings, lifecycle/retention, snapshots and recovery objectives.
9. Store configuration and secrets securely; use infrastructure-as-code and CI/CD after the deployment process is repeatable.
10. Add automated unit/integration tests and representative search-quality test cases.

## Interview positioning

Describe this as an academic hands-on project where you built an event-driven PDF ingestion and search flow using S3, Lambda, OpenSearch and API Gateway. Explain the demonstrated path clearly, then distinguish production improvements from features actually implemented.

For deeper backend interview preparation, be ready to discuss duplicate S3 events, Lambda retries, idempotency, partial failures, indexing consistency, OpenSearch mappings, query design, security and observability.
