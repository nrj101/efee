# Supporting Type Technical Specification

```yaml
---
document_id: TECH-SUPPORT-001
title: Supporting Type Technical Specification
version: 1.1.0
status: Approved

owner: Product Owner
reviewer: CTO

created: 2026-07-17
last_updated: 2026-07-30
---
```

---

# Purpose

This document defines the authoritative implementation contracts for Supporting Types owned by Aggregate Roots.

Supporting Types encapsulate reusable business behaviour and financial facts that belong to an Aggregate but do not justify becoming independent Aggregates.

This specification defines:

- ownership;
- responsibilities;
- owned state;
- construction contract;
- approved public operations;
- business invariants; and
- implementation constraints.

This specification intentionally refines the Software Domain Model.

It defines **how Supporting Types are implemented**, while the Software Domain Model defines **why they exist**.

---

# General Principles

Supporting Types SHALL:

- belong to exactly one Aggregate;
- have no independent lifecycle;
- have no independent business identity;
- never transfer ownership between Aggregates;
- preserve only the business truth assigned to them;
- participate only through their owning Aggregate.

Supporting Types SHALL NOT:

- expose public setters;
- own references to collaborating Aggregates;
- modify Aggregate state directly;
- introduce business behaviour outside their approved responsibilities.

---

# Supporting Types

---

# CorrectionHistory

## Purpose

Preserves the complete historical record of approved Receipt corrections.

## Owner

Receipt Aggregate

## Responsibilities

- preserve correction history;
- preserve historical ordering;
- prohibit historical removal.

## Owned State

| State | Type | Mutable |
|---------|------|----------|
| corrections | Collection of Correction Entries | Yes |

## Construction

```
CorrectionHistory()
```

## Public Operations

```
addCorrection(description)

getCorrections()
```

## Business Invariants

- Corrections are append-only.
- Ordering shall be preserved.
- Historical entries shall never be removed.

---

# ObligationLine

## Purpose

Represents the original financial responsibility for a single Fee Component.

## Owner

FeeObligation Aggregate

## Responsibilities

- preserve Fee Component reference;
- preserve original obligation amount.

## Owned State

| State | Type | Mutable |
|---------|------|----------|
| obligationLineIdentifier | Obligation Line Identifier | No |
| feeComponentIdentifier | Fee Component Identifier | No |
| obligationAmount | Monetary Amount | No |

## Construction

```
ObligationLine(
    obligationLineIdentifier,
    feeComponentIdentifier,
    obligationAmount
)
```

## Public Operations

```
getObligationLineIdentifier()

getFeeComponentIdentifier()

getObligationAmount()
```

## Business Invariants

- Identifier is immutable.
- Fee Component reference is immutable.
- Original Obligation Amount is immutable.
- Original Obligation Amount shall never be negative.

---

# AppliedDiscount

## Purpose

Represents the financial application of an approved Discount.

AppliedDiscount is an immutable financial fact.

## Owner

FeeObligation Aggregate

## Responsibilities

- preserve Discount reference;
- preserve Obligation Line reference;
- preserve applied discount amount;
- preserve application timestamp;
- preserve application reason where applicable.

## Owned State

| State | Type | Mutable |
|---------|------|----------|
| discountIdentifier | Discount Identifier | No |
| obligationLineIdentifier | Obligation Line Identifier | No |
| appliedAmount | Monetary Amount | No |
| applicationTimestamp | Instant | No |
| applicationReason | String | No |

## Construction

```
AppliedDiscount(
    discountIdentifier,
    obligationLineIdentifier,
    appliedAmount,
    applicationTimestamp,
    applicationReason
)
```

## Public Operations

Approved accessors only.

## Business Invariants

- Applied Discounts are immutable.
- Discount Identifier is immutable.
- Obligation Line reference is immutable.
- Applied Amount shall never be negative.
- Historical financial facts shall never be modified.

---

# PaymentAllocation

## Purpose

Represents the financial application of a realised Payment to an Obligation Line owned by a FeeObligation Aggregate.

PaymentAllocation is an immutable financial fact.

## Owner

FeeObligation Aggregate

## Responsibilities

- preserve Payment reference;
- preserve Obligation Line reference;
- preserve allocated amount;
- preserve allocation timestamp;
- preserve allocation reason where applicable.

## Owned State

| State | Type | Mutable |
|---------|------|----------|
| paymentIdentifier | Payment Identifier | No |
| obligationLineIdentifier | Obligation Line Identifier | No |
| allocatedAmount | Monetary Amount | No |
| allocationTimestamp | Instant | No |
| allocationReason | String | No |

## Construction

```
PaymentAllocation(
    paymentIdentifier,
    obligationLineIdentifier,
    allocatedAmount,
    allocationTimestamp,
    allocationReason
)
```

## Public Operations

```
getPaymentIdentifier()

getObligationLineIdentifier()

getAllocatedAmount()

getAllocationTimestamp()

getAllocationReason()
```

No additional public behaviour is approved.

## Business Invariants

- Payment Allocation is immutable.
- Payment Identifier is immutable.
- Obligation Line reference is immutable.
- Allocated Amount shall never be negative.
- Allocation Timestamp shall never change.
- Historical financial facts shall never be modified.

---

# Implementation Constraints

Implementations SHALL:

- validate constructor arguments;
- preserve all Business Invariants;
- expose only approved public operations;
- remain immutable unless explicitly documented otherwise.

Implementations SHALL NOT:

- expose public setters;
- expose undocumented operations;
- modify collaborating Aggregates;
- introduce additional business state;
- introduce additional business responsibilities.

Implementation technology remains outside the scope of this specification.

---

# Traceability

Every Supporting Type SHALL remain fully traceable to:

- Software Domain Model
- Aggregate Technical Specification
- Story Implementation

No Supporting Type may introduce business behaviour not approved by those specifications.

---

# Related Documents

- SoftwareDomainModel.md
- Aggregate Technical Specifications
- Engineering Constitution

---

# Version History

| Version | Date | Description |
|----------|------|-------------|
| 1.0.0 | 2026-07-17 | Initial version |
| 1.1.0 | 2026-07-30 | Aligned with Software Domain Model. Introduced construction contracts, implementation constraints, immutable financial facts, richer PaymentAllocation and AppliedDiscount contracts, and standardized public APIs. |

---

# Approval

Status: Approved

Approved By

- Product Owner
- CTO