# Implementation Guide

## Purpose

Provide implementation guidance for validating the completed **Domain Functional MVP** by executing the complete fee receivables workflow using the synchronized production implementation, approved Domain Model and Application Services.

This guide complements **Story-015** by describing the approved demonstration approach while preserving the Software Architecture, Aggregate ownership, Financial Truth and all documented Business Invariants.

---

# Implementation Objective

Implement a lightweight demonstration application that validates the completed domain engine through execution of the complete fee receivables workflow.

The implementation SHALL:

- construct the required domain objects;
- invoke the approved Application Services;
- execute the complete business workflow;
- validate the final business state;
- display the workflow outcome; and
- remain entirely framework-independent.

The implementation SHALL NOT introduce new business behaviour.

---

# Demonstration Objective

The demonstration exists to answer one question.

> **Can the approved domain model execute the complete fee receivables workflow correctly without any infrastructure?**

Successful execution establishes that Sprint-003 has delivered the project's first **Domain Functional MVP**.

---

# Engineering Baseline

Implementation SHALL begin from the synchronized production implementation established by:

- Story-010 — Fee Obligation Implementation Synchronization
- Story-011 — Fee Obligation Payment Allocation
- Story-012 — Fee Obligation Discount Application
- Story-013 — Payment Service — Payment Allocation
- Story-014 — Receipt Aggregate — RFC-004 Compliance

The demonstration SHALL validate these implementations.

It SHALL NOT reimplement or replace any business behaviour.

---

# Architectural Responsibilities

## FunctionalMvpDemo

The demonstration is responsible for:

- constructing the business scenario;
- invoking approved Application Services;
- displaying workflow progress;
- displaying the final business state; and
- validating successful workflow execution.

The demonstration SHALL NOT implement business rules.

---

## Domain Objects

The participating Aggregates remain responsible for:

- enforcing Business Invariants;
- protecting Aggregate ownership;
- maintaining lifecycle integrity;
- validating business operations; and
- preserving Financial Truth.

The demonstration SHALL interact only through approved public APIs.

---

## Application Services

Application Services remain responsible for:

- orchestrating business workflows;
- coordinating Aggregate collaboration;
- preserving transaction boundaries (conceptually); and
- delegating business decisions to participating Aggregates.

The demonstration SHALL NOT duplicate orchestration logic.

---

# Working Source

Implementation SHALL create the demonstration entry point.

```text
/Sprint-003/Story-015/source/

    FunctionalMvpDemo.java
```

and the accompanying workflow validation test.

```text
/Sprint-003/Story-015/tests/

    FunctionalWorkflowTest.java
```

No additional production classes are authorized unless required to preserve compilation or approved architectural consistency.

---

# Demonstration Workflow

The demonstration SHALL execute the following business scenario.

```text
Student Registered

        │

        ▼

Academic Year Created

        │

        ▼

Fee Structure Created

        │

        ▼

Fee Obligation Created

        │

        ▼

Approved Discount Applied

        │

        ▼

Payment Recorded

        │

        ▼

Payment Allocated

        │

        ▼

Outstanding Amount Verified

        │

        ▼

Receipt Issued

        │

        ▼

Receipt Corrected

        │

        ▼

Final Business Summary Displayed
```

Each step SHALL complete successfully before the next step begins.

---

# Demonstration Sequence

The demonstration SHOULD follow a clear and deterministic execution order.

```text
Create Student

↓

Create Academic Year

↓

Create Fee Structure

↓

Generate Fee Obligation

↓

Apply Approved Discount

↓

Record Payment

↓

Allocate Payment

↓

Verify Outstanding Amount

↓

Issue Receipt

↓

Correct Receipt

↓

Display Final Business Summary
```

The exact implementation remains flexible provided the approved workflow is preserved.

# Validation Responsibilities

The demonstration SHALL verify that:

- every Application Service completes successfully;
- every Aggregate preserves its documented Business Invariants;
- Outstanding Amount remains mathematically correct;
- Aggregate lifecycle consistency;
- Receipt correction preserves immutable audit history; and
- no invalid lifecycle transitions occur.

Business validation SHALL remain inside the participating Aggregates.

---

# Expected Final Business State

At completion, the demonstration SHALL be able to display information equivalent to:

```text
Student

Academic Year

Fee Structure

Fee Obligation

Original Obligation Amount

Applied Discounts

Payment Recorded

Payment Allocations

Outstanding Amount

Receipt Number

Receipt Lifecycle

Correction Count
```

The exact console formatting is implementation-specific.

---

# Workflow Validation Test

`FunctionalWorkflowTest` SHALL execute the same business scenario as the demonstration.

The test SHOULD verify:

- workflow completes successfully;
- expected Aggregate states exist;
- Outstanding Amount is correct;
- Aggregate lifecycle consistency;
- Receipt lifecycle is correct;
- Correction History is preserved; and
- all documented Business Invariants remain satisfied.

The workflow test SHALL validate behaviour rather than console output.

---

# Console Output Guidance

The demonstration SHOULD display workflow progress using simple, readable messages.

Example:

```text
Starting Functional MVP Demonstration...

✓ Student registered

✓ Academic Year created

✓ Fee Structure created

✓ Fee Obligation generated

✓ Discount applied

✓ Payment recorded

✓ Payment allocated

✓ Outstanding Amount verified

✓ Receipt issued

✓ Receipt corrected

✓ Functional MVP completed successfully
```

Console formatting is intentionally non-prescriptive.

---

# Implementation Constraints

Implementation SHALL NOT:

- introduce persistence;
- introduce repositories;
- introduce dependency injection;
- introduce REST APIs;
- introduce messaging;
- introduce framework configuration;
- introduce infrastructure concerns;
- bypass approved Application Services;
- bypass Aggregate public APIs; or
- introduce undocumented business behaviour.

---

# Out of Scope

This Story SHALL NOT implement:

- database integration;
- production deployment;
- web APIs;
- security;
- reporting;
- user interface implementation;
- performance optimization; or
- operational monitoring.

The demonstration exists solely to validate the completed Domain Functional MVP.

---

# Implementation Notes

Implementation SHOULD:

- keep the demonstration small and easy to understand;
- execute the business workflow sequentially;
- avoid unnecessary abstractions;
- clearly separate orchestration from business logic;
- preserve Aggregate ownership boundaries;
- use only approved public APIs;
- produce deterministic output suitable for demonstrations; and
- serve as the reference scenario for future regression testing.

---

# Completion Checklist

Before implementation is considered complete, verify:

- FunctionalMvpDemo executes successfully.
- Complete business workflow demonstrated.
- Workflow validation test passes.
- Outstanding Amount verified.
- Receipt correction verified.
- Aggregate ownership preserved.
- Business Invariants preserved.
- Financial Truth preserved.
- Demonstration remains infrastructure-independent.
- README.md accurately documents the completed implementation.
