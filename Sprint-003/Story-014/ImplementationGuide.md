# Implementation Guide

## Purpose

Provide implementation guidance for extending the synchronized **Receipt Aggregate** to implement the approved Audit and Correction model defined by **RFC-004**.

This guide complements **Story-014** by describing the approved implementation approach while preserving Aggregate ownership, immutable financial history, lifecycle integrity and complete auditability.

---

# Implementation Objective

Extend the synchronized **Receipt Aggregate** implementation established by the Sprint-003 engineering baseline.

The implementation SHALL:

- implement the approved Receipt correction behaviour;
- preserve immutable Receipt acknowledgement information;
- enhance the approved CorrectionHistory Supporting Type;
- preserve append-only historical audit records;
- maintain Aggregate lifecycle consistency; and
- preserve all approved Business Invariants.

The implementation SHALL NOT introduce new business capability.

---

# Aggregate Responsibilities

## Receipt Aggregate

The Receipt Aggregate owns:

- Receipt identity;
- Payment acknowledgement;
- Receipt lifecycle;
- Correction History; and
- Receipt Business Invariants.

The Aggregate SHALL preserve immutable historical business facts throughout its lifecycle.

---

## CorrectionHistory Supporting Type

CorrectionHistory is owned exclusively by the Receipt Aggregate.

CorrectionHistory is responsible for:

- preserving every approved correction;
- preserving historical ordering;
- preventing removal of historical corrections; and
- preserving complete auditability.

CorrectionHistory SHALL conform to **SupportingTypes.md**.

---

# Working Source

Implementation SHALL extend the synchronized Receipt Aggregate.

```text
/Sprint-003/Story-014/source/

    Receipt.java
    ReceiptLifecycle.java
    CorrectionHistory.java
```

The implementation SHALL evolve the existing production code rather than recreate it.

No additional production classes are authorized unless required to preserve compilation or approved architectural consistency.

---

# Aggregate Behaviour

Receipt correction SHALL:

- validate approved correction requests;
- preserve immutable acknowledgement information;
- append a new historical correction;
- preserve historical ordering;
- maintain Aggregate lifecycle consistency;
- preserve Aggregate Business Invariants; and
- complete successfully without modifying historical business facts.

Historical corrections SHALL NEVER be modified or removed.

---

# Aggregate Interaction

The Receipt Aggregate collaborates with:

- Payment Aggregate

The Receipt Aggregate SHALL reference collaborating Aggregates only through approved identifiers or public Aggregate operations.

The Receipt Aggregate SHALL NOT modify Payment Aggregate state.

---

# Lifecycle Responsibilities

Receipt lifecycle transitions SHALL occur only through approved Receipt business operations.

The implementation SHALL:

- preserve lifecycle integrity;
- reject invalid lifecycle transitions;
- preserve historical Receipt information throughout every lifecycle transition; and
- maintain consistency between Receipt state and Correction History.

Lifecycle management remains owned by the Receipt Aggregate.

---

# Validation Responsibilities

The Receipt Aggregate SHALL validate:

- Receipt correction eligibility;
- lifecycle preconditions;
- append-only correction behaviour;
- immutable acknowledgement preservation; and
- all approved Business Invariants.

CorrectionHistory SHALL validate:

- append-only behaviour;
- historical ordering; and
- prevention of historical modification.

---

# Testing Guidance

Unit tests SHOULD validate:

## Successful scenarios

- valid Receipt correction;
- append-only CorrectionHistory;
- immutable acknowledgement preservation;
- valid lifecycle transition;
- preservation of Aggregate Business Invariants.

## Failure scenarios

- invalid correction request;
- correction after prohibited lifecycle transition;
- attempted modification of historical corrections;
- invalid lifecycle transition.

Aggregate behaviour SHALL remain covered by Aggregate-specific unit tests.

---

# Implementation Constraints

Implementation SHALL NOT:

- overwrite historical Receipt information;
- remove CorrectionHistory entries;
- expose mutable internal collections;
- expose public setters;
- modify Payment Aggregate state;
- introduce undocumented Aggregate state;
- duplicate business responsibilities;
- introduce infrastructure concerns outside the approved scope; or
- violate Aggregate ownership boundaries.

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

---

# Implementation Notes

Implementation SHOULD:

- begin with the synchronized production implementation established by Sprint-003;
- evolve the existing Receipt Aggregate rather than recreate it;
- preserve existing implementation structure wherever practical;
- derive CorrectionHistory behaviour directly from SupportingTypes.md;
- preserve immutable historical business facts;
- preserve append-only correction history;
- preserve Aggregate ownership boundaries;
- keep implementation changes localized to the approved Write Scope; and
- avoid introducing unnecessary abstractions.

---

# Completion Checklist

Before implementation is considered complete, verify:

- Receipt correction behaviour has been implemented;
- CorrectionHistory conforms to SupportingTypes.md;
- historical Receipt information remains immutable;
- CorrectionHistory remains append-only;
- lifecycle consistency has been preserved;
- Aggregate ownership remains preserved;
- Business Invariants remain satisfied;
- only approved implementation artifacts have been modified;
- all new unit tests pass; and
- README.md accurately documents the completed implementation.