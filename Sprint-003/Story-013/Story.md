# Story-013

```yaml
---
story_id: STORY-013
sprint: Sprint-003

title: Payment Service — Payment Allocation

status: Approved

owner: Product Owner
reviewer: CTO

created: 2026-07-28
last_updated: 2026-07-28

template: AI-TPL-003 v1.2.0

related_documents:
  - ../../../../architecture/ApplicationServices.md
  - ../../../../architecture/aggregates/FeeObligation.md
  - ../../../../architecture/aggregates/Payment.md
  - ../../../../technical-specification/aggregates/FeeObligation.md
  - ../../../../technical-specification/aggregates/Payment.md
  - ../../../../spec/docs/BusinessRules.md
  - ../../../../spec/docs/workflows/PaymentManagement.md
---
```

---

# Purpose

Extend the existing **PaymentService** Application Service to coordinate the delegation of Payment Allocation to the Fee Obligation Aggregate.

The Application Service orchestrates the workflow between the Payment Aggregate and the Fee Obligation Aggregate while preserving Aggregate ownership, transaction boundaries and Business Invariants.

The Application Service coordinates the workflow only.

Business rules, Payment Allocation management and financial state remain owned by the participating Aggregates.

---

# Business Capability

Fee Collection Orchestration

---

# Business Context

A realised Payment becomes eligible to settle one or more Fee Obligations.

The Payment Aggregate owns the institutional record and lifecycle of the received Payment.

The Fee Obligation Aggregate owns the Student's complete financial responsibility.

The Fee Obligation Aggregate is the authoritative owner of:

- Payment Allocations;
- Outstanding Amount;
- Financial Status; and
- Fee Obligation lifecycle.

The Application Service SHALL NOT manage Payment Allocations directly.

Its responsibility is limited to coordinating the workflow and delegating Payment Allocation to the Fee Obligation Aggregate through its approved public API.

---

# Scope

## In Scope

Extend the existing **PaymentService** Application Service to:

- load the required Aggregates;
- validate workflow preconditions;
- invoke the appropriate Aggregate operations;
- coordinate persistence;
- preserve transaction boundaries; and
- return the application result.

---

## Out of Scope

This Story SHALL NOT implement:

- Payment business rules;
- Fee Obligation business rules;
- Payment Allocation calculations;
- Payment Allocation ownership;
- Outstanding Amount calculations;
- Financial Status management;
- Receipt generation;
- Discount processing;
- approval workflows;
- persistence implementation;
- REST APIs;
- messaging;
- security;
- reporting; or
- user interface behaviour.

---

# Engineering Contract

The Developer SHALL implement only the behaviour required by this Story.

Previously approved behaviour SHALL be preserved unless explicitly modified by this Story.

Only artifacts explicitly authorized by the approved Implementation Contract MAY be modified.

---

# Context Scope

The following artifacts provide the complete engineering context required to implement this Story.

## Primary Documents

- ApplicationServices.md
- Payment Aggregate Design
- Fee Obligation Aggregate Design
- Payment Aggregate Technical Specification
- Fee Obligation Aggregate Technical Specification
- Business Rules
- Payment Management Workflow

Artifacts included within the Context Scope MAY be used to understand the implementation but SHALL NOT be modified unless explicitly included within the approved Implementation Contract.

---

# Implementation Contract

This Story authorizes implementation only within the approved scope defined below.

Artifacts not explicitly listed SHALL NOT be created or modified unless required to preserve compilation or approved architectural consistency.

---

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
/Sprint-003/Story-013/ImplementationGuide.md

/Sprint-003/Story-013/README.md
```

---

## Output Locations

| Artifact | Output Location |
|----------|-----------------|
| PaymentService.java | /Sprint-003/Story-013/source/PaymentService.java |
| PaymentServiceTest.java | /Sprint-003/Story-013/tests/PaymentServiceTest.java |
| ImplementationGuide.md | /Sprint-003/Story-013/ImplementationGuide.md |
| README.md | /Sprint-003/Story-013/README.md |

---

# Dependencies

Implementation depends upon the approved:

- ApplicationServices.md;
- Payment Aggregate Technical Specification;
- Fee Obligation Aggregate Technical Specification;
- Payment Aggregate Design;
- Fee Obligation Aggregate Design;
- Business Rules; and
- Payment Management Workflow.

Implementation SHALL NOT depend upon implementation details of previous Stories.

---

# Preconditions

The following assumptions hold before execution.

- Payment Aggregate implementation already exists.
- Fee Obligation Aggregate implementation already exists.
- PaymentService already exists.
- Repository interfaces already exist.
- Aggregate contracts are approved.
- Payment Allocation behaviour already exists inside the Fee Obligation Aggregate.

---

# Functional Requirements

The PaymentService SHALL:

1. retrieve the requested Payment;
2. verify that the Payment exists;
3. verify that the Payment is eligible for allocation;
4. retrieve the target Fee Obligation;
5. verify that the Fee Obligation exists;
6. delegate Payment Allocation to the Fee Obligation Aggregate through its approved public API;
7. persist the updated Fee Obligation;
8. preserve Aggregate ownership boundaries;
9. preserve transactional consistency; and
10. return the application result.

The Application Service SHALL coordinate the workflow only.

Business decisions remain inside the participating Aggregates.

---

# Non-Functional Requirements

The implementation SHALL:

- remain stateless;
- own no business state;
- avoid business calculations;
- never manage Payment Allocations directly;
- never calculate Outstanding Amount;
- never determine Financial Status;
- preserve Aggregate autonomy;
- preserve transactional integrity;
- remain implementation independent with respect to infrastructure concerns; and
- conform to the approved Software Architecture.

---

# Acceptance Criteria

The Story is complete when:

- the PaymentService coordinates the approved workflow;
- Aggregate ownership remains preserved;
- Payment state is never modified outside the Payment Aggregate;
- Payment Allocations are created only by the Fee Obligation Aggregate;
- Fee Obligation state is modified only through its approved public API;
- no business rules exist within the Application Service;
- transaction boundaries remain explicit; and
- all new tests pass.

---

# Implementation Constraints

The implementation SHALL NOT:

- modify Aggregate internal state directly;
- create or manage Payment Allocations;
- bypass Aggregate public operations;
- duplicate business rules;
- calculate Outstanding Amount;
- determine Financial Status;
- perform Receipt generation;
- implement infrastructure concerns outside the approved scope;
- introduce undocumented responsibilities; or
- violate approved Aggregate ownership boundaries.

---

# Definition of Done

The Story is complete when:

- implementation satisfies every Functional Requirement;
- all Acceptance Criteria are met;
- implementation conforms to the approved Application Service architecture;
- Aggregate boundaries remain preserved;
- repository interactions remain orchestration only;
- implementation follows the approved Story Package;
- README.md accurately documents the completed implementation; and
- no undocumented architectural decisions are introduced.

---

# Notes

This Story extends the existing **PaymentService** introduced in Sprint-002.

The Application Service coordinates collaboration between the Payment Aggregate and the Fee Obligation Aggregate without assuming ownership of business state or business rules.

Payment Allocation remains exclusively owned and managed by the Fee Obligation Aggregate.

The financial effect of a Payment is realised only through the Fee Obligation Aggregate.

---

# Version History

| Version | Date | Description |
|----------|------|-------------|
| 1.0.0 | 2026-07-28 | Initial approved Story for implementing the Record Payment Allocation Application Service. |
| 1.2.0 | 2026-07-28 | Updated to enhance the existing PaymentService, introduced the standardized Implementation Contract, authorized README.md as a mandatory implementation deliverable, clarified Aggregate ownership of Payment Allocation, and aligned with AI-TPL-003 v1.2.0. |