# Story-011 — Fee Obligation Discount Application

```yaml
---
story_id: STORY-011
title: Fee Obligation Discount Application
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

Extend the approved Fee Obligation Aggregate to support the application of approved Discounts.

The enhancement enables authorized reductions to outstanding Fee Obligations while preserving Financial Truth, Aggregate ownership and approved Business Invariants.

Discount Application becomes part of the Aggregate's financial lifecycle and SHALL maintain an accurate Outstanding Amount.

---

# Business Capability

Fee Obligation Discount Application.

---

# Scope

This Story authorizes enhancement of the existing Fee Obligation Aggregate to support Discount Application.

The enhancement includes only behaviour directly required to apply approved Discounts to an existing Fee Obligation.

---

# Implementation Scope

This Story authorizes implementation of:

- Discount Application behaviour within the Fee Obligation Aggregate;
- business validation required before applying a Discount;
- updates to Aggregate financial state resulting from Discount Application; and
- unit tests validating Discount Application behaviour.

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
/Sprint-003/Story-011/source/FeeObligation.java
```

### Tests

```text
/Sprint-003/Story-011/tests/FeeObligationTest.java
```

### Documentation

```text
/Sprint-003/Story-011/README.md
```

---

## Output Locations

| Artifact | Output Location |
|----------|-----------------|
| FeeObligation.java | /Sprint-003/Story-011/source/FeeObligation.java |
| FeeObligationTest.java | /Sprint-003/Story-011/tests/FeeObligationTest.java |
| README.md | /Sprint-003/Story-011/README.md |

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

- accept valid Discounts;
- validate Discount values before applying them;
- reduce Outstanding Amount correctly;
- prevent Outstanding Amount from becoming negative;
- prevent application of invalid Discounts;
- preserve Aggregate financial consistency after every successful Discount;
- preserve all previously approved Business Invariants; and
- remain internally consistent after every successful Discount Application.

---

# Out of Scope

This Story SHALL NOT implement:

- Payment Allocation;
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
- reuse existing financial validation patterns established by the Aggregate;
- use the complete Aggregate context before introducing implementation changes; and
- keep implementation changes localized to the smallest practical portion of the Aggregate.

---

# Completion Checklist

Before marking the Story complete, verify:

- Discount Application behaviour has been implemented;
- Outstanding Amount is updated correctly;
- invalid Discounts are rejected;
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