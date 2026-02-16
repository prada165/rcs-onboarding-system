## Technical Design

### 1 Flowchart: End-to-End Lifecycle
The path from template creation to final provisioning.

```mermaid
graph TD
    A[Admin: Create Template] --> B{Form Type Exists?}
    B -- Yes --> C[Deactivate Old Versions]
    B -- No --> D[Save New Template]
    C --> D
    D --> E[Template Active]

    E --> F[Customer: Submit Data]
    F --> G{JSON Schema Validation}
    G -- Invalid --> H[Return 400 Bad Request]
    G -- Valid --> I[Save Submission: 'SUBMITTED']

    I --> J[Reviewer: Approve/Reject]
    J -- Reject --> K[Status: 'REJECTED']
    J -- Approve --> L[Status: 'APPROVED']
    
    L --> M[Emit FormApprovedEvent]
    M -.-> N[Async: Notification Module]
    N --> O[Alert Technical Team]
```

### 2. Sequence Diagram: Submission Validation
Workflow for processing incoming customer onboarding data.
```mermaid
sequenceDiagram
    participant Customer
    participant Service as SubmissionService
    participant Validator as SchemaValidator
    participant DB as H2 Database

    Customer->>Service: POST /submissions
    Service->>DB: Fetch LATEST Active Schema
    Service->>Validator: validate(formData, schema)
    alt is Valid
        Service->>DB: Save Submission (SUBMITTED)
        Service-->>Customer: 201 Created
    else is Invalid
        Service-->>Customer: 400 Bad Request (Errors)
    end
```

### 3. Sequence Diagram: Approval & Notification
(Future Scope/Extension)
```mermaid
sequenceDiagram
    participant Reviewer
    participant Service as WorkflowService
    participant EventBus
    participant Listener as NotificationModule

    Reviewer->>Service: Approve Submission
    rect rgb(240, 240, 240)
        Service->>Service: Update Status to 'APPROVED'
        Service->>Service: Log Audit Trail
    end
    Service->>EventBus: emit FormApprovedEvent
    Service-->>Reviewer: 200 OK
    
    Note over EventBus, Listener: Asynchronous Process
    EventBus->>Listener: OnApplicationEvent
    Listener->>TechnicalTeam: "Proceed with Provisioning"
```