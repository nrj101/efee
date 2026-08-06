# Sprint-003 — Functional MVP Implementation

```yaml
---
document_id: SPR-003
title: Functional MVP Implementation
version: 2.1.0
status: Approved

owner: Product Owner
reviewer: Chief Architect

created: 2026-07-27
last_updated: 2026-08-06
---
```

---

# Sprint Goal

Deliver the first Functional MVP of the Student Fee Receivables Platform by completing the core fee receivables workflow while preserving the approved Product Specification, Software Architecture, Technical Specifications and validated Engineering Baseline.

Sprint-003 completes the Financial Truth Model by enabling Fee Obligations to receive Discounts and Payments while accurately maintaining Outstanding Amount, financial state transitions and Receipt auditability.

The Sprint also establishes the Engineering Baseline required for Aggregate Enhancement Stories by synchronizing the existing Fee Obligation implementation with the latest approved Technical Specifications before introducing additional business capability.

The Sprint intentionally focuses on implementation of the approved Story Packages.

Infrastructure concerns including persistence integration, REST APIs, messaging, user interfaces and deployment remain outside the Sprint scope.

---

# Business Outcome

Sprint-003 establishes the project's first Domain Functional MVP.

Upon completion, the platform SHALL be capable of executing the complete core fee receivables workflow entirely through the approved Domain Model and Application Services while preserving Financial Truth, Aggregate ownership, lifecycle consistency and approved Business Invariants.

The Domain Functional MVP represents the first complete implementation of the platform's primary business capability independent of persistence technologies, external interfaces and infrastructure-specific implementations.

---

# Objectives

Sprint-003 aims to:

- synchronize the existing Fee Obligation implementation with the approved Technical Specification;
- complete the Financial Truth Model;
- implement Fee Obligation Payment Allocation;
- implement Fee Obligation Discount Application;
- preserve approved Financial Truth and Business Invariants;
- complete the Fee Collection business workflow;
- establish the project's first Domain Functional MVP; and
- continue validating the AI Engineering Framework across multiple independent Story implementations.

---

# Sprint Deliverables

Sprint-003 shall deliver:

- synchronized production implementation;
- complete Domain Functional MVP implementation;
- default and Interactive CLI demonstrations;
- workflow validation tests;
- complete core fee receivables workflow;
- approved Story Packages;
- automated unit tests;
- engineering validation;
- Sprint-003 Retrospective.

---

# In Scope

Implementation of:

- Fee Obligation specification synchronization;
- Fee Obligation Payment Allocation;
- Fee Obligation Discount Application;
- Record Payment Allocation Application Service;
- Domain Functional MVP demonstration;
- Default CLI demonstration;
- Interactive CLI demonstration;
- Demo scenario construction;
- Workflow orchestration.

Including:

- Aggregate synchronization where required;
- Aggregate behaviour;
- Aggregate lifecycle;
- Outstanding Amount calculation;
- Financial Truth preservation;
- Business Invariants;
- Application Service orchestration;
- Supporting Types where required;
- unit tests;
- Story Packages; and
- documentation reconciliation where required.

---

# Out of Scope

The following remain intentionally excluded.

## Persistence Integration

Repositories, ORM mappings, database implementation and persistence infrastructure.

---

## REST APIs

Controllers, DTOs, request validation and API contracts.

---

## Infrastructure

Framework configuration, dependency injection, messaging, scheduling, caching and logging.

---

## Security

Authentication, authorization and auditing infrastructure.

---

## Reporting

Queries, dashboards and analytical views.

---

## External Integrations

Payment gateways, notifications, ERP integration and third-party systems.

---

## User Interface

Desktop, mobile and web user interfaces.

---

# Stories

| Story     | Description                                   | Status  |
| --------- | --------------------------------------------- | ------- |
| Story-010 | Fee Obligation Implementation Synchronization | Planned |
| Story-011 | Fee Obligation Payment Allocation             | Planned |
| Story-012 | Fee Obligation Discount Application           | Planned |
| Story-013 | Payment Service — Payment Allocation          | Planned |
| Story-014 | Functional MVP Demonstration & Reconciliation | Planned |


---

# Story Execution Order

Stories SHALL be implemented in the following sequence.

Story-010
    ↓
Story-011
    ↓
Story-012
    ↓
Story-013
    ↓
Story-014

Each Story assumes successful completion of all preceding Stories unless explicitly documented otherwise.

---

# Expected Deliverables

Each Story SHALL produce an approved Story Package.

```text
Sprint-003/
│   Sprint-003.md
│   Sprint-003-Retrospective.md
│
├───Story-010
│   │   README.md
│   │   Story.md
│   │
│   ├───source
│   │       FeeObligation.java
│   │       ObligationLine.java
│   │       FeeObligationLifecycle.java
│   │
│   └───tests
│           FeeObligationTest.java
│           ObligationLineTest.java
│           FeeObligationLifecycleTest.java
│
├───Story-011
│   │   README.md
│   │   Story.md
│   │
│   ├───source
│   │       FeeObligation.java
│   │       PaymentAllocation.java
│   │
│   └───tests
│           FeeObligationTest.java
│           PaymentAllocationTest.java
│
├───Story-012
│   │   README.md
│   │   Story.md
│   │
│   ├───source
│   │       FeeObligation.java
│   │       AppliedDiscount.java
│   │
│   └───tests
│           FeeObligationTest.java
│           AppliedDiscountTest.java
│
│
├───Story-013
│   │   README.md
|   |   ImplementationGuide.md
│   │   Story.md
│   │
│   ├───source
│   │       PaymentService.java
│   │       Payment.java
│   │       PaymentLifecycle.java
│   │       FeeObligation.java
│   │
│   └───tests
│           PaymentServiceTest.java
│           PaymentTest.java
│           FeeObligationTest.java
│
│
└───Story-014
    │   README.md
    |   ImplementationGuide.md
    │   Story.md
    │
    ├───source
    │       FunctionalMvpDemo.java
    │       DemoResult.java
    │       DemoScenarioFactory.java
    │       DemoScenarioType.java
    │       DemoScenario.java
    │       FunctionalWorkflowRunner.java
    │
    └───tests
            FunctionalWorkflowTest.java
```

---

# Production Implementation

```text
app/
└── src/
    ├── main/
    └── test/
```

The production implementation SHALL remain framework-independent and consistent with the approved Product Specification, Software Architecture, Technical Specifications and validated Engineering Baseline.

Sprint-003 extends the approved Engineering Baseline by first synchronizing the existing Fee Obligation implementation with the latest approved specifications before implementing new business capabilities.

---

# Engineering Principles

All implementations SHALL:

- preserve Aggregate ownership;
- preserve Business Invariants;
- preserve lifecycle integrity;
- preserve Financial Truth;
- preserve mathematical correctness of all financial calculations;
- expose only approved public behaviour;
- avoid introducing undocumented functionality;
- remain independent of persistence technologies; and
- remain independent of application frameworks.

---

# Aggregate Enhancement Stories

Sprint-003 introduces **Aggregate Enhancement Stories**.

Unlike Aggregate Foundation Stories, Aggregate Enhancement Stories begin with the existing approved production implementation and incrementally extend that implementation while preserving previously approved behaviour.

Aggregate Enhancement Stories SHALL:

- begin with the approved production implementation;
- preserve all previously approved behaviour unless explicitly modified by the Story;
- authorize only the implementation artifacts listed in the approved Write Scope;
- remain within the approved Aggregate contract;
- update only the implementation artifacts explicitly authorized by the Story Package; and
- preserve complete compatibility with previously approved Business Rules and Technical Specifications.

Aggregate Enhancement Stories do not require **ImplementationGuide.md**.

Whenever an approved specification changes in a way that requires updating an existing implementation without introducing a new business capability, a dedicated Story SHALL first synchronize the implementation with the latest approved specifications before subsequent enhancement Stories are implemented.

Whenever a Story introduces a new Supporting Type approved by the Software Domain Model or SupportingTypes.md, the Story SHALL explicitly authorize creation of the corresponding production source file and corresponding unit test within its approved Write Scope.

---

# AI Engineering Validation

Sprint-003 continues validation of the AI Engineering Framework.

The Sprint validates:

- Aggregate Enhancement Story workflow;
- Aggregate Enhancement Story repeatability;
- Story Package completeness;
- Engineering Constitution effectiveness;
- implementation reproducibility;
- implementation traceability;
- AI implementation determinism;
- Supporting Type implementation workflow;
- Application Service implementation workflow; and
- Functional MVP implementation workflow.

The Sprint also validates that independent AI implementations consistently preserve:

- Aggregate ownership;
- Business Invariants;
- Financial Truth;
- lifecycle consistency;
- approved implementation boundaries; and
- Story Package compliance.

---

# Engineering Decisions

The following engineering decisions became part of the validated AI Engineering Framework during Sprint-003.

## Aggregate Enhancement Stories

Aggregate Enhancement Stories do not require **ImplementationGuide.md**.

Aggregate Enhancement Stories begin with the existing approved production implementation rather than a previous Story Package implementation.

Aggregate Enhancement Stories extend previously approved behaviour while preserving complete compatibility with the approved Technical Specifications.

The approved production implementation becomes the engineering baseline for every subsequent Aggregate Enhancement Story.

---

## Story Templates

Different categories of Stories MAY use different approved Story templates.

The Story metadata SHALL include the **template** field to preserve engineering traceability and template evolution.

---

## Supporting Types

Whenever the Software Domain Model and a Technical Specification describe the same Supporting Type, the Software Domain Model remains the authoritative semantic definition.

The Technical Specification SHALL refine that definition into an implementation contract while remaining semantically equivalent.

Whenever a Story introduces a new Supporting Type approved by the Software Domain Model or SupportingTypes.md, the Story SHALL explicitly authorize creation of the corresponding production source file and unit test within its approved Write Scope.

---

## Implementation Synchronization

Whenever an approved specification changes in a way that requires updating an existing implementation without introducing new business capability, a dedicated Story SHALL first synchronize the implementation with the latest approved specifications.

Subsequent enhancement Stories SHALL build upon the synchronized implementation baseline.

---

## Demonstration Architecture

The Domain Functional MVP demonstration SHALL separate:

- scenario construction;
- workflow orchestration; and
- presentation.

DemoScenarioFactory SHALL construct demonstration scenarios.

FunctionalWorkflowRunner SHALL execute the approved business workflow.

FunctionalMvpDemo SHALL remain responsible only for user interaction and presentation.

---

# Sprint Acceptance Criteria

Sprint-003 is complete when:

- the existing Fee Obligation implementation has been synchronized with the approved Technical Specification;
- Payment Allocation has been implemented;
- Discount Application has been implemented;
- Payment Allocation Application Service has been implemented;
- the complete Domain Functional MVP executes successfully;
- Financial Truth is preserved throughout the workflow;
- Aggregate ownership remains consistent with the approved Software Architecture;
- all Business Invariants remain preserved;
- all Story Packages have been completed;
- all unit tests pass;
- Sprint Retrospective has been completed; and
- no undocumented architectural decisions have been introduced.

---

# Definition of Done

Sprint-003 is complete when:

- All the stories listed above have been completed and approved;
- all approved implementation artifacts have been produced;
- production implementation has been synchronized with the latest approved Technical Specifications;
- Default and Interactive Domain Functional MVP demonstrations execute successfully from the Java console;
- complete fee receivables workflow has been demonstrated;
- Story Packages remain fully traceable to the approved specifications;
- engineering documentation has been reconciled where required;
- AI Engineering Framework validation objectives have been satisfied; and
- Sprint-003-Retrospective.md has been completed.

---

# Success Criteria

Successful completion of Sprint-003 establishes:

- the project's first Domain Functional MVP;
- a validated Financial Truth implementation;
- validated Aggregate Enhancement Story workflow;
- validated Supporting Types implementation workflow;
- validated Application Service implementation workflow;
- a synchronized engineering baseline for future implementation Sprints; and
- readiness for subsequent product implementation Sprints.

---

# Dependencies

Sprint-003 depends upon the approved:

- Product Specification;
- Software Architecture;
- Aggregate Technical Specifications;
- SupportingTypes.md;
- Business Rules;
- Engineering Constitution; and
- approved Story definitions.

Implementation SHALL NOT depend upon undocumented implementation behaviour from previous Sprints.

---

# Version History

| Version | Date | Description |
|----------|------|-------------|
| 1.0.0 | 2026-07-27 | Initial Sprint definition. |
| 2.0.0 | 2026-08-04 | Introduced the Fee Obligation Implementation Synchronization Story, adopted the Aggregate Enhancement Story workflow, eliminated the standalone Financial Status Story by incorporating lifecycle behaviour into Aggregate enhancement Stories, renumbered Sprint Stories, formalized Supporting Type implementation rules, documented implementation synchronization principles, expanded AI Engineering validation objectives and aligned the Sprint with the finalized Domain Functional MVP roadmap. |
| 2.1.0 | 2026-08-06 | Expanded Story-014 to include Default CLI demonstration, Interactive CLI demonstration, DemoScenarioFactory, FunctionalWorkflowRunner and reusable demonstration scenarios. |

---

# Approval

**Status:** Approved

## Approved By

- Product Owner
- CTO

## Approval Date

2026-08-04