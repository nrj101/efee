# Story-010 — Fee Obligation Payment Allocation

```yaml
---
story_id: STORY-010
title: Fee Obligation Payment Allocation
version: 1.1.0
status: Approved

owner: Product Owner
reviewer: CTO

sprint: Sprint-003

template: AI-TPL-002 v1.2.0

related_documents:
  - ProductSpecification.md
  - SoftwareArchitecture.md
  - FeeObligation.md
  - SupportingTypes.md
  - BusinessRules.md
---
```

---

# Purpose

Extend the approved Fee Obligation Aggregate to support allocation of realised Payments against outstanding Fee Obligations.

The enhancement enables Fee Obligations to progressively settle outstanding balances while preserving Financial Truth, Aggregate ownership and approved Business Invariants.

---

# Business Capability

Fee Obligation Payment Allocation.

---

# Scope

This Story authorizes enhancement of the existing Fee Obligation Aggregate to support Payment Allocation.

The enhancement includes only behaviour directly required to apply approved Payment Allocations to an existing Fee Obligation.

---

# Implementation Scope

This Story authorizes implementation of:

- Payment Allocation behaviour within the Fee Obligation Aggregate;
- business validation required for Payment Allocation;
- updates to Aggregate financial state resulting from Payment Allocation; and
- unit tests validating Payment Allocation behaviour.

---

# Engineering Contract

The Developer SHALL implement only the behaviour required by this Story.

Previously approved behaviour SHALL be preserved unless explicitly modified by this Story.

Only artifacts explicitly authorized by the approved Implementation Contract MAY be modified.

---

# Context Scope

The following artifacts provide the complete engineering context required to implement this Story.

## Source

```text
source/
    FeeObligation.java
    ObligationLine.java
    FeeObligationLifecycle.java
```

## Tests

```text
tests/
    FeeObligationTest.java
    ObligationLineTest.java
    FeeObligationLifecycleTest.java
```

## Specifications

```text
FeeObligation.md
SupportingTypes.md
BusinessRules.md
SoftwareArchitecture.md
```

Artifacts included within the Context Scope MAY be used to understand the Aggregate but SHALL NOT be modified unless explicitly included within the approved Implementation Contract.

---

# Implementation Contract

This Story authorizes implementation only within the approved scope defined below.

Artifacts not explicitly listed SHALL NOT be created or modified unless required to preserve compilation or approved architectural consistency.

---

## Write Scope

### Source

```text
/Sprint-003/Story-010/source/FeeObligation.java
```

### Tests

```text
/Sprint-003/Story-010/tests/FeeObligationTest.java
```

### Documentation

```text
/Sprint-003/Story-010/README.md
```

---

## Output Locations

| Artifact | Output Location |
|----------|-----------------|
| FeeObligation.java | /Sprint-003/Story-010/source/FeeObligation.java |
| FeeObligationTest.java | /Sprint-003/Story-010/tests/FeeObligationTest.java |
| README.md | /Sprint-003/Story-010/README.md |

---

# Dependencies

Implementation depends upon the approved:

- Product Specification;
- Software Architecture;
- Fee Obligation Technical Specification;
- SupportingTypes.md; and
- Business Rules.

Implementation SHALL NOT depend upon implementation details of previous Stories.

---

# Acceptance Criteria

The Fee Obligation Aggregate SHALL:

- accept valid Payment Allocations;
- validate allocated amounts before applying them;
- reduce Outstanding Amount correctly;
- prevent Outstanding Amount from becoming negative;
- preserve Aggregate invariants;
- reject invalid Payment Allocations; and
- remain internally consistent after every successful allocation.

---

# Out of Scope

This Story SHALL NOT implement:

- Discount Application;
- Financial Status enhancements beyond those directly required for Payment Allocation;
- Receipt generation;
- Application Service orchestration;
- persistence;
- REST APIs;
- messaging;
- infrastructure; or
- future Sprint-003 Stories.

---

# Implementation Notes

Implementation SHOULD:

- begin with the approved production implementation contained within the Context Scope;
- evolve the existing Aggregate rather than recreate it;
- preserve existing implementation structure wherever practical;
- use the complete Aggregate context before introducing implementation changes; and
- keep implementation changes localized to the smallest practical portion of the Aggregate.

---

# Completion Checklist

Before marking the Story complete, verify:

- Payment Allocation behaviour has been implemented;
- Outstanding Amount is updated correctly;
- Business Invariants have been preserved;
- previously approved behaviour remains unchanged;
- only approved artifacts have been modified;
- existing tests continue to pass;
- new tests validate the approved enhancement; and
- README.md accurately documents the completed implementation.

---

# Version History

| Version | Date | Description |
|----------|------|-------------|
| 1.0.0 | Initial Story definition. |
| 1.1.0 | Introduced the standardized Implementation Contract, authorized README.md as a mandatory implementation deliverable, clarified dependency rules, and aligned with AI-TPL-002 v1.2.0. |