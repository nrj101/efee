# Story-012 — Fee Obligation Discount Application

```yaml
---
story_id: STORY-012
title: Fee Obligation Discount Application
version: 2.0.0
status: Approved

owner: Product Owner
reviewer: CTO

sprint: Sprint-003

template: AI-TPL-004 v1.0.0

related_documents:
  - ProductSpecification.md
  - SoftwareArchitecture.md
  - SoftwareDomainModel.md
  - FeeObligation.md
  - SupportingTypes.md
  - BusinessRules.md
---
```

---

# Purpose

Extend the synchronized Fee Obligation implementation established by **Story-010** to support application of approved Discounts against outstanding Fee Obligations.

The enhancement enables authorized financial concessions while preserving Financial Truth, Aggregate ownership and approved Business Invariants.

This Story also introduces the approved **AppliedDiscount Supporting Type** into the implementation.

---

# Business Capability

Fee Obligation Discount Application.

---

# Scope

This Story authorizes enhancement of the synchronized Fee Obligation Aggregate established by Story-010 to support Discount Application.

The enhancement includes only behaviour directly required to apply approved Discounts to an existing Fee Obligation.

This Story assumes successful completion of Story-010.

---

# Implementation Scope

This Story authorizes implementation of:

- Discount Application behaviour within the Fee Obligation Aggregate;
- implementation of the AppliedDiscount Supporting Type;
- business validation required before applying a Discount;
- updates to Aggregate financial state resulting from Discount Application; and
- unit tests validating Discount Application behaviour.

---

# Engineering Contract

The Developer SHALL implement only the behaviour required by this Story.

The synchronized production implementation established by Story-010 SHALL be treated as the engineering baseline.

Previously approved behaviour SHALL be preserved unless explicitly modified by this Story.

Only artifacts explicitly authorized by the approved Implementation Contract MAY be modified.

Supporting Types introduced by this Story SHALL conform to **SupportingTypes.md**.

---

# Context Scope

The following artifacts provide the complete engineering context required to implement this Story.

## Existing Production Source

```text
source/
    FeeObligation.java
    ObligationLine.java
    FeeObligationLifecycle.java
```

## Existing Production Tests

```text
tests/
    FeeObligationTest.java
    ObligationLineTest.java
    FeeObligationLifecycleTest.java
```

## Engineering Specifications

```text
SoftwareArchitecture.md
SoftwareDomainModel.md
FeeObligation.md
SupportingTypes.md
BusinessRules.md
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
/Sprint-003/Story-012/source/FeeObligation.java

/Sprint-003/Story-012/source/AppliedDiscount.java
```

### Tests

```text
/Sprint-003/Story-012/tests/FeeObligationTest.java

/Sprint-003/Story-012/tests/AppliedDiscountTest.java
```

### Documentation

```text
/Sprint-003/Story-012/README.md
```

No additional implementation artifacts are approved.

---

## Output Locations

| Artifact | Output Location |
|----------|-----------------|
| FeeObligation.java | /Sprint-003/Story-012/source/FeeObligation.java |
| AppliedDiscount.java | /Sprint-003/Story-012/source/AppliedDiscount.java |
| FeeObligationTest.java | /Sprint-003/Story-012/tests/FeeObligationTest.java |
| AppliedDiscountTest.java | /Sprint-003/Story-012/tests/AppliedDiscountTest.java |
| README.md | /Sprint-003/Story-012/README.md |

---

# Dependencies

Implementation depends upon the approved:

- Product Specification;
- Software Architecture;
- Software Domain Model;
- Fee Obligation Aggregate Technical Specification;
- SupportingTypes.md; and
- Business Rules.

SupportingTypes.md is the authoritative implementation contract for Supporting Types introduced by this Story.

Implementation SHALL begin from the synchronized production implementation established by Story-010.

Implementation SHALL NOT depend upon previous Story Package implementations.

---

# Acceptance Criteria

The Fee Obligation Aggregate SHALL:

- accept valid Discounts;
- validate Discount values before applying them;
- reduce Outstanding Amount correctly;
- prevent Outstanding Amount from becoming negative;
- preserve historical financial facts;
- preserve Aggregate Business Invariants;
- reject invalid Discounts;
- implement AppliedDiscount in accordance with SupportingTypes.md; and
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

- begin with the synchronized production implementation established by Story-010;
- evolve the existing Aggregate rather than recreate it;
- preserve existing implementation structure wherever practical;
- implement AppliedDiscount as an independent Supporting Type;
- derive the Supporting Type implementation directly from SupportingTypes.md;
- use the complete Aggregate context before introducing implementation changes; and
- keep implementation changes localized to the smallest practical portion of the Aggregate.

Implementation SHALL NOT:

- invent additional Supporting Type responsibilities;
- invent additional Supporting Type state;
- invent additional Supporting Type behaviour; or
- introduce undocumented Aggregate behaviour.

---

# Completion Checklist

Before marking the Story complete, verify:

- synchronized production implementation has been preserved;
- Discount Application behaviour has been implemented;
- AppliedDiscount Supporting Type has been implemented;
- Outstanding Amount is updated correctly;
- historical financial facts remain preserved;
- Business Invariants have been been preserved;
- Supporting Type conforms to SupportingTypes.md;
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
| 1.1.0 | Introduced standardized Implementation Contract and aligned with AI-TPL-002. |
| 2.0.0 | Aligned with the finalized Aggregate Enhancement Story framework, adopted AI-TPL-004, authorized AppliedDiscount as an independent Supporting Type, established Story-010 as the synchronized implementation baseline, incorporated the Software Domain Model as authoritative engineering context, and aligned Supporting Type implementation with the finalized Sprint-003 engineering rules. |