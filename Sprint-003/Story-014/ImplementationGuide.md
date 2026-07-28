# Implementation Guide

## Purpose

Provide implementation guidance for extending the existing **Receipt Aggregate** to fully implement the approved Audit and Correction model defined by **RFC-004**.

This guide complements **Story-014** by describing the approved implementation approach while preserving Aggregate ownership, lifecycle integrity, immutable financial history and complete historical auditability.

---

# Implementation Objective

Extend the existing **Receipt Aggregate** introduced in Sprint-002 to fully realize the approved Receipt correction behaviour.

The implementation SHALL:

- preserve immutable Receipt acknowledgement information;
- record approved Receipt corrections through an append-only Correction History;
- preserve historical business facts;
- maintain approved lifecycle transitions;
- preserve all documented Business Invariants; and
- remain fully compliant with RFC-004.

The implementation SHALL NOT introduce additional business capability.

---

# Architectural Responsibilities

## Receipt Aggregate

The Receipt Aggregate is responsible for:

- preserving Receipt identity;
- preserving Payment acknowledgement;
- preserving Receipt Number;
- preserving acknowledgement timestamp;
- maintaining Correction History;
- managing Receipt lifecycle; and
- preserving complete historical auditability.

The Receipt Aggregate SHALL remain the exclusive owner of these responsibilities.

---

## Correction History

Correction History is an internal Supporting Type owned exclusively by the Receipt Aggregate.

Its responsibilities include:

- preserving approved Receipt corrections;
- maintaining append-only correction history;
- supporting complete historical reconstruction; and
- preventing removal or modification of historical correction records.

Correction History SHALL NOT become independently owned.

---

## Payment Aggregate

The Payment Aggregate owns:

- Payment identity;
- Payment lifecycle;
- Payment realization; and
- accepted Payment information.

The Receipt Aggregate SHALL acknowledge an accepted Payment.

The Receipt Aggregate SHALL NOT modify Payment state.

---

# Working Source

Implementation SHALL extend the existing Receipt Aggregate introduced in Sprint-002.

```text
/Sprint-003/Story-014/source/

    Receipt.java

    CorrectionHistory.java
```

The implementation extends the approved correction behaviour while preserving the Aggregate contract established by the Receipt Aggregate Technical Specification.

No additional production classes are authorized unless required to preserve compilation or approved architectural consistency.

---

# Aggregate Behaviour

The Receipt Aggregate owns all Receipt correction behaviour.

Typical correction workflow:

```text
Receipt.correct(...)

        │

        ▼

Validate correction request

        │

        ▼

Append Correction History

        │

        ▼

Preserve original acknowledgement

        │

        ▼

Transition lifecycle

        │

        ▼

Preserve Business Invariants
```

All behaviour SHALL remain inside the Receipt Aggregate.

---

# Correction Model

Receipt corrections SHALL follow the append-only model established by RFC-004.

Approved workflow:

```text
Original Receipt

        │

        ▼

Approved Correction

        │

        ▼

Append Correction History

        │

        ▼

Receipt remains historically reconstructable
```

The original Receipt information SHALL never be modified or removed.

---

# Lifecycle Behaviour

Approved lifecycle:

```text
Issued

    │

    ├────────────► Retired

    │

    ▼

Corrected
```

Implementation SHALL preserve:

- valid lifecycle transitions;
- irreversible transitions;
- immutable historical information; and
- complete auditability.

Retired Receipts SHALL remain immutable.

---

# Validation Responsibilities

The Receipt Aggregate SHALL validate:

- correction request is provided;
- Receipt lifecycle permits correction;
- lifecycle transitions remain valid;
- historical acknowledgement information remains preserved; and
- all documented Business Invariants.

Correction History SHALL validate:

- append-only behaviour;
- valid correction records; and
- preservation of existing history.

---

# Business Invariants

Implementation SHALL preserve:

- Receipt Identifier is immutable.
- Payment Identifier is immutable.
- Receipt Number is immutable.
- Acknowledgement Timestamp is immutable.
- Correction History is append-only.
- Historical Receipt information is never destroyed.
- Receipt acknowledges exactly one accepted Payment.
- Aggregate ownership remains preserved.

These invariants SHALL remain true throughout every approved business operation.

---

# Error Handling

The Aggregate SHALL reject:

- missing correction information;
- invalid lifecycle transitions;
- attempts to modify immutable business facts;
- attempts to replace historical correction records; and
- any operation violating documented Business Invariants.

Business validation failures SHALL originate from the Receipt Aggregate.

---

# Testing Guidance

Unit tests SHOULD validate:

## Successful Behaviour

- Receipt created successfully.
- Valid correction accepted.
- Correction appended.
- Lifecycle transitions to Corrected.
- Historical acknowledgement preserved.
- Multiple corrections remain historically available.

---

## Failure Behaviour

- Missing correction information.
- Invalid lifecycle transition.
- Retired Receipt corrected.
- Historical information modified.
- Existing correction history replaced.

Tests SHALL validate Aggregate behaviour only.

Infrastructure remains outside scope.

---

# Implementation Constraints

Implementation SHALL NOT:

- overwrite Receipt acknowledgement information;
- modify Receipt Identifier;
- modify Payment Identifier;
- modify Receipt Number;
- remove Correction History;
- replace historical correction records;
- expose public setters;
- modify Payment Aggregate state;
- introduce undocumented Aggregate state;
- introduce infrastructure concerns;
- violate Aggregate ownership boundaries; or
- violate RFC-004.

---

# Out of Scope

This Story SHALL NOT implement:

- Payment processing;
- Payment Allocation;
- Fee Obligation behaviour;
- Receipt generation;
- Approval workflow implementation;
- persistence;
- repositories;
- REST APIs;
- messaging;
- security;
- reporting; or
- user interface behaviour.

Approval remains a cross-cutting business process and SHALL NOT become part of the Receipt Aggregate.

---

# Implementation Notes

Implementation SHOULD:

- extend the existing Receipt Aggregate rather than redesign it;
- preserve the existing public API defined by the Aggregate Technical Specification;
- delegate all correction history management to the CorrectionHistory Supporting Type where appropriate;
- preserve immutable financial history;
- follow the append-only correction model defined by RFC-004;
- preserve Aggregate ownership boundaries; and
- keep implementation changes localized to the approved Write Scope.

---

# Completion Checklist

Before implementation is considered complete, verify:

- Receipt correction behaviour implemented.
- Correction History remains append-only.
- Original Receipt information preserved.
- Historical auditability preserved.
- Lifecycle integrity preserved.
- Business Invariants preserved.
- Aggregate ownership preserved.
- RFC-004 compliance verified.
- Implementation conforms to the approved Receipt Aggregate Technical Specification.
- All new tests pass.
- README.md accurately documents the completed implementation.