# Implementation Guide

## Purpose

Provide implementation guidance for extending the existing **PaymentService** Application Service to coordinate the delegation of Payment Allocation to the Fee Obligation Aggregate.

This guide complements **Story-013** by describing the approved implementation approach while preserving the architectural responsibilities of the participating Aggregates.

---

# Implementation Objective

Extend the existing **PaymentService** introduced in Sprint-002 with the capability to coordinate the **Record Payment Allocation** business workflow.

The implementation SHALL:

- retrieve the required Aggregates;
- validate application-level workflow preconditions;
- delegate Payment Allocation to the Fee Obligation Aggregate through its approved public API;
- coordinate persistence; and
- return the application result.

The implementation SHALL NOT introduce business rules.

---

# Architectural Responsibilities

## PaymentService

The Application Service is responsible for:

- coordinating the business workflow;
- loading required Aggregates;
- validating workflow preconditions;
- invoking Aggregate operations;
- coordinating persistence;
- preserving transaction boundaries; and
- returning the application result.

The Application Service SHALL NOT:

- create Payment Allocations;
- manage Outstanding Amount;
- determine Financial Status;
- modify Aggregate internal state;
- perform business calculations; or
- own business rules.

---

## Payment Aggregate

The Payment Aggregate owns:

- Payment identity;
- Payment lifecycle;
- Payment realization state; and
- Payment validation required for its own lifecycle.

The Application Service SHALL interact with the Payment Aggregate only through its approved public API.

---

## Fee Obligation Aggregate

The Fee Obligation Aggregate owns:

- Payment Allocations;
- Outstanding Amount;
- Financial Status;
- Fee Obligation lifecycle; and
- all Business Invariants related to the Student's financial responsibility.

Payment Allocation SHALL be delegated to the Fee Obligation Aggregate through its approved public API.

The Application Service SHALL NOT manage any of these responsibilities.

---

# Working Source

Implementation SHALL extend the existing Application Service introduced in Sprint-002.

```text
/Sprint-003/Story-013/source/

    PaymentService.java
```

The existing implementation provides:

- recordPayment(...)
- realisePayment(...)

This Story extends the service with:

- allocatePayment(...)

No additional production classes are authorized unless required to preserve compilation or approved architectural consistency.

---

# Repository Usage

The Application Service coordinates repository interaction only.

Typical workflow:

- retrieve Payment;
- retrieve Fee Obligation;
- invoke Aggregate operation;
- persist updated Fee Obligation.

Repository implementations remain outside the scope of this Story.

---

# Aggregate Interaction

The Application Service SHALL delegate Payment Allocation to the Fee Obligation Aggregate.

Typical interaction:

```text
PaymentService

    │

    ├── Load Payment

    ├── Verify Payment

    ├── Load Fee Obligation

    ├── FeeObligation.allocatePayment(...)

    ├── Save Fee Obligation

    └── Return Result
```

The Application Service SHALL NOT directly manipulate Aggregate internal state.

---

# Validation Responsibilities

## Application Service Validation

The Application Service MAY validate:

- Payment exists;
- Payment eligible for allocation;
- Fee Obligation exists; and
- workflow preconditions.

---

## Aggregate Validation

The Fee Obligation Aggregate SHALL validate:

- Payment Allocation rules;
- allocation eligibility;
- Outstanding Amount updates;
- Financial Status transitions; and
- all approved Business Invariants.

The Payment Aggregate SHALL validate only Payment-related lifecycle rules.

---

# Transaction Boundary

The complete workflow SHALL execute within a single Application Service transaction.

Approved sequence:

```text
Load Payment

↓

Verify Payment

↓

Load Fee Obligation

↓

Delegate Payment Allocation

↓

Persist Fee Obligation

↓

Commit Transaction
```

The Application Service owns the transaction.

The participating Aggregates own the business behaviour.

---

# Error Handling

The Application Service SHALL terminate the workflow when:

- Payment cannot be found;
- Payment is not eligible for allocation;
- Fee Obligation cannot be found; or
- the Fee Obligation rejects the requested Payment Allocation.

Business validation errors SHALL originate from the participating Aggregates.

---

# Testing Guidance

Unit tests SHOULD validate orchestration behaviour only.

Typical success scenario:

- Payment retrieved;
- Payment eligible;
- Fee Obligation retrieved;
- Payment Allocation delegated;
- Fee Obligation persisted;
- successful result returned.

Typical failure scenarios:

- Payment not found;
- Payment not eligible;
- Fee Obligation not found;
- Aggregate rejects Payment Allocation;
- persistence failure.

Aggregate business behaviour SHALL remain covered by Aggregate-specific tests.

---

# Implementation Constraints

Implementation SHALL NOT:

- create Payment Allocations;
- modify Outstanding Amount;
- determine Financial Status;
- modify Aggregate internal state directly;
- bypass Aggregate public operations;
- duplicate Aggregate business rules;
- introduce infrastructure concerns outside approved scope; or
- violate Aggregate ownership boundaries.

---

# Out of Scope

This Story SHALL NOT implement:

- Payment business rules;
- Fee Obligation business rules;
- Payment Allocation calculations;
- Discount processing;
- Receipt generation;
- persistence implementation;
- REST APIs;
- messaging;
- security;
- reporting; or
- user interface behaviour.

---

# Implementation Notes

Implementation SHOULD:

- extend the existing PaymentService rather than create a new Application Service;
- keep orchestration methods small and focused;
- delegate all business decisions to the participating Aggregates;
- preserve Aggregate ownership boundaries;
- preserve the existing coding style established in Sprint-002; and
- keep implementation changes localized to the approved Write Scope.

---

# Completion Checklist

Before implementation is considered complete, verify:

- PaymentService has been extended with the approved Payment Allocation workflow;
- orchestration follows the approved business workflow;
- Aggregate ownership remains preserved;
- Payment Allocation is delegated to the Fee Obligation Aggregate;
- no business rules exist within the Application Service;
- transaction boundaries remain explicit;
- repository interactions remain orchestration only;
- implementation conforms to the approved Software Architecture;
- all new tests pass; and
- README.md accurately documents the completed implementation.