# Fee Obligation Aggregate Technical Specification

```yaml
---
document_id: ATS-FEEOBLIGATION-001
title: Fee Obligation Aggregate Technical Specification
version: 1.5.0
status: Approved

owner: Product Owner
reviewer: CTO

created: 2026-07-06
last_updated: 2026-07-30

related_documents:
  - ../../spec/docs/SoftwareDomainModel.md
  - ../../spec/docs/SupportingTypes.md
  - ../../spec/docs/BusinessRules.md
  - ../../spec/docs/workflows/FeeObligationManagement.md
  - ../../spec/docs/rfc/RFC-001-Financial-Truth-Model.md
  - ../../architecture/aggregates/FeeObligation.md
---
```

---

# Purpose

This document defines the authoritative implementation contract for the Fee Obligation Aggregate.

It refines the approved Software Domain Model and Software Architecture by defining the complete Aggregate contract required for implementation while remaining independent of programming language, persistence technology, implementation framework and infrastructure.

The Fee Obligation Aggregate Technical Specification defines:

- Aggregate responsibilities;
- owned, referenced and derived state;
- lifecycle behaviour;
- business invariants;
- public operations;
- approved Supporting Types; and
- persistence traceability.

It specifies **what** the Fee Obligation Aggregate must do without prescribing **how** it is implemented.

Supporting Type implementation contracts are defined by **SupportingTypes.md**.

---

# Responsibilities

The Fee Obligation Aggregate owns the complete financial responsibility of a Student for an Academic Year.

It is responsible for:

- preserving Fee Obligation identity;
- maintaining Student, Academic Year and Fee Structure references;
- preserving the original Obligation Lines;
- managing Applied Discounts as immutable financial facts;
- managing Payment Allocations as immutable financial facts;
- deriving and maintaining Outstanding Amount;
- preserving historical financial truth; and
- managing the Fee Obligation lifecycle.

The Fee Obligation Aggregate intentionally does **not** own:

- Student identity;
- Academic Year definition;
- Fee Structure policy;
- Discount approval;
- Payment lifecycle; or
- Receipt lifecycle.

The Fee Obligation Aggregate is the authoritative owner of the Student's financial responsibility.

These business truths remain owned by collaborating Aggregates.

---

# Owned State

The Fee Obligation Aggregate owns the following business state.

| State | Type | Required | Mutable | Description |
|--------|------|----------|----------|-------------|
| feeObligationIdentifier | Fee Obligation Identifier | Yes | No | Immutable Aggregate identity |
| studentIdentifier | Student Identifier | Yes | No | Student responsible for the obligation |
| academicYearIdentifier | Academic Year Identifier | Yes | No | Governing Academic Year |
| feeStructureIdentifier | Fee Structure Identifier | Yes | No | Governing Fee Structure |
| obligationLines | Collection\<ObligationLine\> | Yes | No | Original financial obligations |
| appliedDiscounts | Collection\<AppliedDiscount\> | Yes | Yes | Immutable financial facts recording approved concessions |
| paymentAllocations | Collection\<PaymentAllocation\> | Yes | Yes | Immutable financial facts recording realised settlement |
| outstandingAmount | Monetary Amount | Yes | Yes | Derived Aggregate state |
| lifecycleState | Fee Obligation Lifecycle | Yes | Yes | Current lifecycle |


No additional owned business state is approved.

---

# Referenced State

The Fee Obligation Aggregate references externally owned business information but does not own it.

| Aggregate | Business Purpose |
|-----------|------------------|
| Student | Identify the financial owner |
| Academic Year | Establish the governing academic period |
| Fee Structure | Establish the governing charging policy |
| Discount | Validate approved concessions |
| Payment | Validate realised payments |

Referenced business information SHALL remain externally owned.

The Fee Obligation Aggregate SHALL NOT modify referenced Aggregate state.

---

# Derived State

The Fee Obligation Aggregate owns one approved derived business state.

| Derived State | Derived From |
|---------------|--------------|
| Outstanding Amount | Obligation Lines, Applied Discounts and Payment Allocations |

Outstanding Amount SHALL always be reproducible from the Aggregate's preserved financial facts.

The authoritative financial facts remain:

- Original Obligation Lines
- Applied Discounts
- Payment Allocations

Outstanding Amount MAY be persisted as an implementation optimisation provided it always remains consistent with the preserved financial facts.

No additional derived business state is approved.

---

# Lifecycle

The Fee Obligation Aggregate supports the following lifecycle.

```text
Active
    │
    ▼
Retired
```

Lifecycle transitions are irreversible.

Retired Fee Obligations remain permanently preserved.

Only one lifecycle state may exist at any point in time.

---

# Business Invariants

The implementation SHALL preserve the following Business Invariants.

## Identity

- Fee Obligation Identifier is immutable.
- Student Identifier is immutable.
- Academic Year Identifier is immutable.
- Fee Structure Identifier is immutable.

## Obligation Integrity

- Every Fee Obligation contains one or more Obligation Lines.
- Obligation Line identifiers are unique within the Aggregate.
- Obligation Lines shall not contain null entries.
- Original Obligation Lines represent the financial responsibility established from the governing Fee Structure.
- Individual Obligation Lines are immutable. 
- Original Obligation Lines shall never be added, removed or replaced after Aggregate construction.

## Financial Truth

- Applied Discounts are immutable financial facts.
- Payment Allocations are immutable financial facts.
- Historical financial facts shall never be modified or deleted.
- Outstanding Amount shall never become negative.
- Outstanding Amount shall always remain consistent with preserved financial facts.
- Outstanding Amount shall always be reproducible from preserved financial facts.

## Ownership

- Applied Discounts belong exclusively to one Fee Obligation.
- Payment Allocations belong exclusively to one Fee Obligation.
- Only the Fee Obligation Aggregate may modify its owned state.
- Aggregate ownership boundaries shall always be preserved.

## Lifecycle

- Retired Fee Obligations remain immutable.

These invariants SHALL remain true throughout every permitted lifecycle transition and business operation.

---

# Approved Implementation Types

The following domain types participate in the approved Aggregate contract.

- Fee Obligation Identifier
- Fee Obligation Lifecycle
- Obligation Line
- Applied Discount
- Payment Allocation

Supporting Type implementation contracts SHALL conform to SupportingTypes.md.

No additional publicly observable domain types are approved.

---

# Public API

The Public API defines the complete externally observable behaviour of the Fee Obligation Aggregate.

Every public operation SHALL preserve all documented Business Invariants.

---

## Constructor

```text
FeeObligation(
    feeObligationIdentifier,
    studentIdentifier,
    academicYearIdentifier,
    feeStructureIdentifier,
    obligationLines
)
```

Creates a valid Fee Obligation.

The constructor SHALL:

- establish Aggregate identity;
- associate Student;
- associate Academic Year;
- associate Fee Structure;
- establish the complete original Obligation Lines that define the initial financial responsibility;
- derive the initial Outstanding Amount;
- initialise empty Applied Discounts;
- initialise empty Payment Allocations;
- establish the Active lifecycle;
- preserve all documented Business Invariants.

---

## Business Operations

### applyDiscount(
    appliedDiscount
)

Applies an approved Discount to the Fee Obligation.

Applied Discounts represent immutable financial facts.

**Preconditions**

- Fee Obligation is Active.
- Discount has been approved.
- Applied Discount is valid.
- Applied Discount conforms to SupportingTypes.md.

**Postconditions**

- Applied Discount becomes owned by the Aggregate.
- Outstanding Amount is recalculated.
- Historical financial facts remain preserved.
- All Business Invariants remain preserved.

---

### allocatePayment(
    paymentAllocation
)

Records the allocation of a realised Payment.

Payment Allocations represent immutable financial facts.

**Preconditions**

- Fee Obligation is Active.
- Payment has been realised.
- Payment Allocation is valid.
- Payment Allocation conforms to SupportingTypes.md.
- Allocation shall not cause Outstanding Amount to become negative.

**Postconditions**

- Payment Allocation becomes owned by the Aggregate.
- Outstanding Amount is recalculated.
- Historical financial facts remain preserved.
- All Business Invariants remain preserved.

---

### retire()

Transitions the Fee Obligation to the Retired lifecycle state.

**Preconditions**

- Fee Obligation is Active.

**Postconditions**

- Lifecycle becomes Retired.
- Historical financial information remains preserved.
- All Business Invariants remain preserved.

---

## Accessors

```text
getFeeObligationIdentifier()

getStudentIdentifier()

getAcademicYearIdentifier()

getFeeStructureIdentifier()

getObligationLines()

getAppliedDiscounts()

getPaymentAllocations()

getOutstandingAmount()

getLifecycleState()
```

Accessors expose approved Aggregate information only.

Accessors SHALL NOT modify Aggregate state.

No additional public operations are approved by this specification.

---

# Supporting Types

The following Supporting Types participate in the approved Aggregate contract.

Their implementation contracts are defined by **SupportingTypes.md**.

---

## Fee Obligation Identifier

Defines the immutable business identity of a Fee Obligation.

Responsibilities

- uniquely identify a Fee Obligation;
- remain immutable throughout the Aggregate lifecycle.

Business Invariants

- Identifier never changes.
- Identifier uniquely identifies exactly one Fee Obligation.

---

## Obligation Line

Defines a single original financial obligation.

Responsibilities

- preserve the original Fee Component responsibility;
- preserve the original obligation amount.

Business Invariants

- Every Obligation Line belongs to exactly one Fee Obligation.
- Every Obligation Line is immutable.
- Original Obligation Amount is immutable.

---

## Applied Discount

Defines the immutable application of an approved Discount.

Responsibilities

- preserve Discount application;
- preserve financial concession history.

Business Invariants

- Every Applied Discount belongs to exactly one Fee Obligation.
- Applied Discounts are immutable financial facts.
- Historical Applied Discounts are never modified.

---

## Payment Allocation

Defines the immutable application of a realised Payment.

Responsibilities

- preserve settlement history;
- preserve allocation history.

Business Invariants

- Every Payment Allocation belongs to exactly one Fee Obligation.
- Payment Allocations are immutable financial facts.
- Historical Payment Allocations are never modified.

---

## Fee Obligation Lifecycle

Defines the approved lifecycle of the Aggregate.

Responsibilities

- represent operational state;
- govern lifecycle transitions.

Business Invariants

- Only one lifecycle state exists at any time.
- Lifecycle transitions follow the approved lifecycle.
- Retired Fee Obligations remain immutable.

---

# Persistence Traceability

The following business concepts are represented by the Fee Obligation Aggregate.

| Business Concept | Classification |
|------------------|----------------|
| Fee Obligation | Aggregate Root |
| Fee Obligation Identifier | Owned State |
| Student Identifier | Owned State |
| Academic Year Identifier | Owned State |
| Fee Structure Identifier | Owned State |
| Obligation Lines | Owned State |
| Applied Discounts | Owned State |
| Payment Allocations | Owned State |
| Outstanding Amount | Derived Owned State |
| Fee Obligation Lifecycle | Owned State |

The Fee Obligation Aggregate does not persist:

- Students;
- Academic Years;
- Fee Structures;
- Discount definitions;
- Payments; or
- Receipts.

Persistent representation SHALL remain consistent with this Aggregate Technical Specification, SupportingTypes.md and the Software Domain Model.

---

# Consistency Requirements

Implementation SHALL preserve:

- Fee Obligation identity integrity;
- governing reference integrity;
- historical financial truth;
- immutable financial facts;
- Outstanding Amount consistency;
- lifecycle integrity;
- Aggregate ownership boundaries; and
- all documented Business Invariants.

Financial correctness SHALL remain valid after every successful business operation.

---

# Collaboration Contract

The Fee Obligation Aggregate collaborates with the following Aggregates.

| Aggregate | Collaboration Purpose |
|-----------|-----------------------|
| Student | Establish financial ownership |
| Academic Year | Define governing academic period |
| Fee Structure | Define original charging policy |
| Discount | Validate approved Discounts |
| Payment | Validate realised Payments |

Collaborations SHALL occur exclusively through approved Aggregate references.

The Fee Obligation Aggregate owns the complete financial responsibility of the Student.

Ownership of business truth SHALL NOT transfer between collaborating Aggregates.

---

# Implementation Constraints

Implementation SHALL

- validate constructor inputs;
- validate every business operation;
- preserve Aggregate ownership;
- preserve lifecycle integrity;
- preserve historical financial truth;
- preserve immutable financial facts;
- maintain Outstanding Amount consistency;
- reject duplicate Obligation Line identifiers;
- reject null Obligation Lines;
- prevent modification of Original Obligation Lines after Aggregate construction;
- prevent Outstanding Amount becoming negative;
- preserve all documented Business Invariants; and
- prevent external modification of owned collections.

Implementation SHALL NOT

- expose mutable internal collections;
- expose public setters;
- permit arbitrary modification of Outstanding Amount;
- modify historical Applied Discounts;
- modify historical Payment Allocations;
- modify Retired Fee Obligations;
- expose undocumented public operations;
- introduce undocumented Aggregate state; or
- violate Aggregate ownership boundaries.

Implementation technology remains outside the scope of this specification.

---

# Story Traceability

Initially implemented through

- Sprint-001 / Story-005

Synchronized with this specification through

- Sprint-003 / Story-010

Extended through

- Sprint-003 / Story-011 (Payment Allocation)

Future Stories MAY extend implementation while preserving this Aggregate Technical Specification.

---

# Related Documents

- SoftwareDomainModel.md
- SupportingTypes.md
- BusinessRules.md
- FeeObligationManagement.md
- RFC-001 – Financial Truth Model
- Fee Obligation Aggregate Design

---

# Version History

| Version | Date | Description |
|----------|------|-------------|
| 1.0.0 | 2026-07-06 | Initial version. |
| 1.1.0 | 2026-07-13 | Added complete Aggregate contract, Public API, Aggregate State, Business Invariants, Lifecycle, Ownership rules and Implementation Constraints. |
| 1.2.0 | 2026-07-14 | Aligned with RFC-001. Clarified Financial Truth Model, introduced Applied Discounts and Payment Allocations as owned financial facts, and defined Outstanding Amount as derived Aggregate state. |
| 1.3.0 | 2026-07-15 | Standardized lifecycle representation, Supporting Types and Financial Truth wording. |
| 1.4.0 | 2026-07-17 | Adopted standardized ATS structure. |
| 1.5.0 | 2026-07-30 | Removed update() from the Aggregate contract. Established Original Obligation Lines as immutable business facts. Aligned the Aggregate with SupportingTypes.md and the refined Software Domain Model. Strengthened immutable financial fact and Financial Truth invariants. |

---

# Approval

**Status:** Approved

## Approved By

- Product Owner
- CTO

## Approval Date

2026-07-30