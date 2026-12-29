# Architecture and processing flow

## Implemented logical architecture

```mermaid
flowchart TD
    U[User uploads PDF] --> S3A[S3 document bucket]
    S3A -->|Object-created event| PDF[Lambda: pdftotxt]
    PDF -->|Extracted text object| S3B[S3 intermediate bucket]
    S3B -->|Object-created event| IDX[Lambda: upload-to-search]
    IDX --> OS[Amazon OpenSearch Service]

    Q[User search request] --> API[API Gateway]
    API --> SG[Lambda: search-gateway]
    API --> SF[Lambda: searchFunction]
    SF -->|Search query| OS
    OS -->|Matching documents| SF
    SF --> API
    API --> R[Search response]
```

The assignment architecture depicts the overall document-ingestion and search components. The implementation report provides evidence for the S3 buckets, four Lambda functions, OpenSearch indexing and a successful search result.

## Component responsibilities

### Document ingestion

1. A PDF is uploaded to the document S3 bucket.
2. An S3 object-created event invokes `pdftotxt`.
3. The function extracts text from the PDF using PyPDF.
4. The extracted text is written to the intermediate S3 bucket.
5. The intermediate bucket's object-created event invokes `upload-to-search`.
6. The indexing function sends the extracted document content to the OpenSearch domain.

### Search

1. A client sends an HTTP request to API Gateway.
2. The API Gateway routes the request to the configured Lambda integration.
3. The search handler builds and executes a query against OpenSearch.
4. The matching document fields are returned through the API.

The assignment specifies a root route integrated with `search-gateway` and a `/search` route integrated with `searchFunction`. The report confirms the search result but does not provide a full API contract; request and response schemas should be documented only after inspecting the actual deployed code.

## Security boundaries

- S3 buckets should block public access unless a documented use case requires otherwise.
- Lambda execution roles should grant only the S3 actions and object prefixes each function needs.
- OpenSearch access should be restricted using network controls, IAM and fine-grained access control as appropriate.
- Avoid using a master/admin OpenSearch identity for routine application access.
- Keep credentials, tokens, account IDs, ARNs and domain endpoints out of public documentation.

## Reliability considerations

S3 notifications and Lambda processing are asynchronous. Design for duplicate delivery, retries and partial failure:
- Use stable document identifiers and idempotent indexing.
- Track processing status and correlate logs across stages.
- Configure failure destinations or dead-letter handling where appropriate.
- Make failed documents safely reprocessable.
- Decide what should happen when a PDF is replaced or deleted.

## What the report does not establish

The implementation report does not demonstrate production load testing, a complete CI/CD pipeline, OCR for scanned PDFs, automated deletion propagation, a tested disaster-recovery process or quantified search relevance/latency. Treat these as future work, not completed features.
