# Story-013 — Record Payment Allocation Application Service

```yaml
---
story_id: STORY-013
title: Payment Service — Payment Allocation
version: 2.0.0
status: Approved

owner: Product Owner
reviewer: CTO

sprint: Sprint-003

template: AI-TPL-005 v1.0.0

related_documents:
  - ProductSpecification.md
  - SoftwareArchitecture.md
  - SoftwareDomainModel.md
  - ApplicationServices.md
  - FeeObligation.md
  - Payment.md
  - BusinessRules.md
  - PaymentManagement.md
---
```

---

# Purpose

Extend the synchronized **PaymentService** Application Service to coordinate delegation of Payment Allocation to the Fee Obligation Aggregate.

The Application Service orchestrates collaboration between the Payment Aggregate and the Fee Obligation Aggregate while preserving Aggregate ownership boundaries, transaction boundaries and Financial Truth.

The Application Service coordinates the workflow only.

Business rules, Payment Allocation ownership and financial state remain owned by the participating Aggregates.

---

# Business Capability

Record Payment Allocation.

---

# Scope

This Story authorizes enhancement of the synchronized PaymentService implementation to support the Record Payment Allocation workflow.

The Application Service coordinates existing Aggregate behaviour only.

This Story assumes successful completion of Story-010 and Story-011.

---

# Implementation Scope

This Story authorizes implementation of:

- Application Service orchestration;
- Aggregate coordination;
- workflow precondition validation;
- invocation of approved Aggregate operations;
- persistence coordination;
- transaction coordination; and
- unit tests validating orchestration behaviour.

This Story SHALL NOT introduce new business rules.

---

# Engineering Contract

The Developer SHALL implement only the orchestration behaviour required by this Story.

The synchronized production implementation SHALL be treated as the engineering baseline.

Previously approved Aggregate behaviour SHALL be preserved.

Business rules SHALL remain owned exclusively by the participating Aggregates.

Where supporting infrastructure (such as repositories or transaction management) has not yet been introduced into the synchronized production implementation, the Application Service SHALL preserve the existing architecture and SHALL NOT introduce speculative infrastructure to satisfy conceptual workflow descriptions.

Only artifacts explicitly authorized by the approved Implementation Contract MAY be modified.

---

# Context Scope

## Existing Production Source

```text
source/
    PaymentService.java
    Payment.java
    PaymentLifecycle.java
    FeeObligation.java
```

## Existing Production Tests

```text
tests/
    PaymentServiceTest.java
```

## Engineering Specifications

```text
SoftwareArchitecture.md
SoftwareDomainModel.md
ApplicationServices.md
Payment.md
FeeObligation.md
BusinessRules.md
PaymentManagement.md
```

Artifacts included within the Context Scope MAY be used to understand the implementation but SHALL NOT be modified unless explicitly included within the approved Implementation Contract.

---

# Implementation Contract

Only the following artifacts MAY be modified.

## Write Scope

### Source

```text
/Sprint-003/Story-013/source/PaymentService.java
```

### Tests

```text
/Sprint-003/Story-013/tests/PaymentServiceTest.java
```

### Documentation

```text
/Sprint-003/Story-013/README.md
```

No additional implementation artifacts are approved.

---

## Output Locations

| Artifact | Output Location |
|----------|-----------------|
| PaymentService.java | /Sprint-003/Story-013/source/PaymentService.java |
| PaymentServiceTest.java | /Sprint-003/Story-013/tests/PaymentServiceTest.java |
| README.md | /Sprint-003/Story-013/README.md |

---

# Dependencies

Implementation depends upon the approved:

- Product Specification;
- Software Architecture;
- Software Domain Model;
- Application Service Architecture;
- Payment Aggregate Technical Specification;
- Fee Obligation Aggregate Technical Specification;
- Business Rules; and
- Payment Management Workflow.

Implementation SHALL begin from the synchronized production implementation established by Stories-010 and 011.

Implementation SHALL NOT depend upon previous Story Package implementations.

---

# Preconditions

Before execution:

- Payment Aggregate exists.
- Fee Obligation Aggregate exists.
- PaymentService exists.
- Aggregate contracts are approved.
- Payment Allocation behaviour already exists inside the Fee Obligation Aggregate.

---

# Functional Requirements

The PaymentService SHALL:

1. operate on the participating Aggregate instances supplied by the calling boundary;
2. verify the Payment Aggregate reference exists;
3. verify the Payment is eligible for allocation;
4. verify the Fee Obligation Aggregate reference exists;
5. assemble the Payment Allocation value required for delegation;
6. invoke FeeObligation.allocatePayment(...);
7. coordinate persistence when persistence infrastructure becomes available;
8. preserve Aggregate ownership boundaries;
9. preserve transaction boundaries when transaction infrastructure becomes available; and
10. return the application result.

Business rules SHALL remain inside the participating Aggregates.

---

# Non-Functional Requirements

Implementation SHALL:

- remain stateless;
- own no business state;
- perform no business calculations;
- never manage Payment Allocations directly;
- never calculate Outstanding Amount;
- never update Aggregate lifecycle directly;
- preserve Aggregate autonomy;
- preserve transaction boundaries;
- remain infrastructure independent; and
- conform to the approved Software Architecture.

---

# Acceptance Criteria

The Application Service SHALL:

- coordinate the approved workflow;
- invoke only approved Aggregate operations;
- preserve Aggregate ownership boundaries;
- preserve Financial Truth;
- preserve transaction boundaries;
- avoid implementing business rules;
- avoid modifying Aggregate state directly; and
- remain internally consistent after every successful orchestration.

---

# Implementation Constraints

Implementation SHALL NOT:

- modify Aggregate internal state directly;
- create Payment Allocations;
- calculate Outstanding Amount;
- update Aggregate lifecycle directly;
- duplicate Aggregate business rules;
- bypass Aggregate public APIs;
- introduce undocumented responsibilities; or
- violate Aggregate ownership boundaries.

---

# Definition of Done

The Story is complete when:

- every Functional Requirement has been implemented;
- all Acceptance Criteria have been satisfied;
- Application Service architecture has been preserved;
- Aggregate ownership remains preserved;
- repository interaction remains orchestration only;
- only approved artifacts have been modified;
- README.md accurately documents the implementation; and
- all new tests pass.

---

# Notes

This Story extends the existing PaymentService introduced during Sprint-002.

Payment Allocation remains exclusively owned by the Fee Obligation Aggregate.

The Application Service coordinates collaboration only.

No financial behaviour is transferred from the participating Aggregates.

---

# Version History

| Version | Date | Description |
|----------|------|-------------|
| 1.0.0 | Initial version. |
| 1.2.0 | Standardized Story Package and Implementation Contract. |
| 2.0.0 | Adopted AI-TPL-005 Application Service Story template, aligned with the synchronized implementation baseline established by Story-010, incorporated the Software Domain Model as authoritative engineering context, and clarified that the Application Service performs orchestration only while Aggregate operations maintain lifecycle consistency and Financial Truth. |