# Implementation Guide

## Purpose

Provide implementation guidance for validating the completed **Domain Functional MVP** by executing the complete fee receivables workflow using the synchronized production implementation, approved Domain Model and Application Services.

This guide complements **Story-014** by describing the approved demonstration architecture while preserving the Software Architecture, Aggregate ownership, Financial Truth and all documented Business Invariants.

---

# Implementation Objective

Implement a lightweight console demonstration application that validates the completed Domain Functional MVP through execution of the complete fee receivables workflow.

The implementation SHALL:

- construct approved demonstration scenarios;
- invoke approved Application Services;
- execute the complete business workflow;
- validate the final business state;
- display workflow progress and results;
- support both deterministic and interactive execution; and
- remain entirely framework-independent.

The implementation SHALL NOT introduce new business behaviour.

---

# Demonstration Objective

The demonstration exists to answer one question.

> **Can the approved Domain Model execute the complete fee receivables workflow correctly without any infrastructure?**

Successful execution establishes that Sprint-003 has delivered the project's first executable **Domain Functional MVP**.

The demonstration is intended for:

- developer validation;
- stakeholder demonstrations;
- exploratory testing;
- regression validation; and
- future Sprint demonstration scenarios.

---

# Engineering Baseline

Implementation SHALL begin from the synchronized production implementation established by:

- Story-010 — Fee Obligation Implementation Synchronization
- Story-011 — Fee Obligation Payment Allocation
- Story-012 — Fee Obligation Discount Application
- Story-013 — Payment Service — Payment Allocation

The demonstration SHALL validate these implementations.

It SHALL NOT reimplement or replace any business behaviour.

---

# Demonstration Architecture

The demonstration layer exists entirely within:

```text
application.demo
```

The demonstration layer SHALL orchestrate existing business behaviour.

Business behaviour SHALL remain exclusively inside:

- Domain Aggregates
- Value Objects
- Application Services

---

# Architectural Responsibilities

## FunctionalMvpDemo

Responsibilities:

- application entry point;
- start the demonstration;
- launch the demonstration menu;
- terminate gracefully.

---

## Demo Menu

Responsibilities:

- present available demonstration modes;
- collect console selections;
- invoke the requested demonstration.

The menu SHALL remain independent of business behaviour.

---

## DemoScenarioFactory

Responsibilities:

- construct complete demonstration scenarios;
- construct deterministic scenarios;
- construct interactive scenarios;
- centralize demonstration data creation;
- isolate object construction from workflow execution.

The factory SHALL NOT execute business workflows.

---

## Demonstration Workflow

Responsibilities:

- execute the approved workflow;
- invoke approved Application Services;
- coordinate Aggregate collaboration;
- return the resulting business state.

The workflow SHALL NOT duplicate Aggregate logic.

---

## Console Presentation

Responsibilities:

- display workflow progress;
- display business summary;
- display execution outcome.

Console formatting remains implementation-specific.

---

## Domain Objects

Aggregates remain responsible for:

- Business Invariants;
- lifecycle integrity;
- Aggregate ownership;
- Financial Truth;
- business validation.

The demonstration SHALL interact only through approved public APIs.

---

## Application Services

Application Services remain responsible for:

- business orchestration;
- Aggregate collaboration;
- conceptual transaction boundaries;
- delegating business decisions to Aggregates.

The demonstration SHALL NOT duplicate orchestration logic.

---

# Working Source

Implementation SHALL create the demonstration package.

```text
/Sprint-003/Story-014/source/application/demo/
```

The package SHALL contain:

- FunctionalMvpDemo;
- DemoScenarioFactory;
- supporting demonstration classes as required.

Implementation SHALL also provide:

```text
/Sprint-003/Story-014/tests/

    FunctionalWorkflowTest.java
```

Additional demonstration support classes are permitted provided they remain localized inside the approved demonstration package.

---

# Demonstration Modes

## Default Demonstration

The default demonstration SHALL:

- execute immediately;
- require no operator input;
- use deterministic demonstration data;
- produce deterministic output.

This mode serves automated validation and regression testing.

---

## Interactive Demonstration

The interactive demonstration SHALL:

- present a console menu;
- prompt only for business-facing values;
- provide sensible default values;
- automatically generate technical identifiers;
- execute the identical workflow used by the Default Demonstration.

This mode serves stakeholder demonstrations and manual exploration.

---

# Demonstration Workflow

Both execution modes SHALL execute the identical business workflow.

```text
Student Created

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

Payment Realised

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

Business Summary Displayed
```

Each step SHALL complete successfully before the next begins.

---

# Demonstration Sequence

The implementation SHOULD execute:

```text
Construct Demonstration Scenario

↓

Execute Business Workflow

↓

Validate Final Business State

↓

Display Business Summary

↓

Display Workflow Status
```

The exact implementation remains flexible provided the approved workflow is preserved.

---

# Validation Responsibilities

The demonstration SHALL verify that:

- Application Services complete successfully;
- Aggregate Business Invariants remain satisfied;
- Outstanding Amount remains mathematically correct;
- Aggregate lifecycle integrity is preserved;
- Receipt correction preserves immutable audit history;
- no invalid lifecycle transitions occur.

Business validation SHALL remain inside the participating Aggregates.

---

# Expected Final Business Summary

The demonstration SHOULD display information equivalent to:

```text
Student

Academic Year

Fee Structure

Original Fee

Applied Discount

Payment

Outstanding Amount

Receipt Lifecycle

Correction Count

Workflow Status
```

Console formatting remains implementation-specific.

---

# Workflow Validation Test

FunctionalWorkflowTest SHALL validate the identical workflow executed by the demonstration.

The test SHOULD verify:

- workflow completes successfully;
- expected Aggregate states exist;
- Outstanding Amount is correct;
- Aggregate lifecycle integrity;
- Receipt lifecycle;
- immutable correction history;
- documented Business Invariants.

The workflow test SHALL validate business behaviour rather than console output.

---

# Console Output Guidance

The demonstration SHOULD display concise workflow progress.

Example:

```text
Starting Functional MVP Demonstration...

✓ Student created

✓ Academic Year activated

✓ Fee Structure created

✓ Fee Obligation created

✓ Discount applied

✓ Payment recorded

✓ Payment realised

✓ Payment allocated

✓ Outstanding Amount verified

✓ Receipt issued

✓ Receipt corrected

✓ Functional MVP completed successfully
```

Interactive mode SHOULD additionally provide:

```text
1. Run Default Demonstration

2. Run Interactive Demonstration

3. Exit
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
- duplicate Aggregate logic;
- bypass approved Application Services;
- bypass Aggregate public APIs;
- introduce undocumented business behaviour.

---

# Out of Scope

This Story SHALL NOT implement:

- database integration;
- production deployment;
- web APIs;
- security;
- graphical user interfaces;
- reporting;
- performance optimization;
- operational monitoring.

The demonstration exists solely to validate the completed Domain Functional MVP.

---

# Implementation Notes

Implementation SHOULD:

- separate scenario construction from workflow execution;
- centralize demonstration data construction within DemoScenarioFactory;
- separate console interaction from business workflow execution;
- preserve Aggregate ownership boundaries;
- use only approved public APIs;
- produce deterministic output for regression validation;
- support interactive execution for demonstrations; and
- serve as the reference demonstration for future Sprint scenarios.

The demonstration SHALL orchestrate existing behaviour only.

It SHALL NOT duplicate business behaviour implemented by the Domain Model or Application Services.

---

# Completion Checklist

Before implementation is considered complete, verify:

- FunctionalMvpDemo executes successfully.
- Default Demonstration executes successfully.
- Interactive Demonstration executes successfully.
- DemoScenarioFactory implemented.
- Complete business workflow demonstrated.
- Workflow validation test passes.
- Outstanding Amount verified.
- Receipt correction verified.
- Aggregate ownership preserved.
- Business Invariants preserved.
- Financial Truth preserved.
- Demonstration remains infrastructure-independent.
- README.md accurately documents the completed implementation.