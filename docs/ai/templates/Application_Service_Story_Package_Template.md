# Application Service Story Package Template

```yaml
---
document_id: AI-TPL-003
title: Application Service Story Package Template
version: 1.1.0
status: Approved

owner: Product Owner
reviewer: Chief Architect

created: 2026-07-18
last_updated: 2026-07-27

related_documents:
  - ../constitution/Engineering-Constitution.md
  - ../prompts/ApplicationServiceDeveloperPrompt.md
  - ../README.md
---
```

---

# Purpose

This document defines the standard structure for Application Service Story Packages used throughout the AI Engineering Framework.

An Application Service Story Package provides the complete engineering context required to implement a single Application Service.

Its purpose is to establish an explicit implementation contract between Product Engineering and AI Engineering while minimizing implementation ambiguity.

---

# Story Package Philosophy

Every Application Service Story SHALL be self-contained.

A Developer should be able to implement the Story using only:

- the approved Story Package;
- approved engineering documentation; and
- the working implementation contained within the Story Package.

Stories SHALL NOT depend upon undocumented assumptions.

Stories SHALL define workflow coordination rather than business behaviour.

Business behaviour remains owned by participating Aggregates.

---

# Standard Story Structure

Every Application Service Story SHOULD contain the following sections.

```text
Story Metadata

Business Objective

Approved Workflow

Participating Aggregates

Required Aggregate Contracts

Implementation Scope

Engineering Contract

Context Scope

Write Scope

Output Locations

Authoritative Engineering Artifacts

Acceptance Criteria

Out of Scope

Completion Checklist
```

Sections that are not applicable may be omitted.

---

# Story Metadata

Every Story SHALL define:

- Story Identifier
- Title
- Status
- Owner
- Related Documents

Stories MAY additionally define:

- Sprint
- Dependencies
- Priority

---

# Business Objective

Describe the business objective of the Application Service.

This section explains why the workflow exists.

It SHALL describe business intent rather than implementation details.

---

# Approved Workflow

Describe the approved business workflow coordinated by the Application Service.

The workflow SHALL describe:

- participating business operation;
- overall execution sequence;
- expected business outcome.

The workflow SHALL NOT redefine business behaviour owned by participating Aggregates.

---

# Participating Aggregates

Identify every Aggregate participating in the approved workflow.

Only Aggregates listed in this section are approved participants.

If implementation requires additional participating Aggregates, implementation SHALL stop and clarification SHALL be requested.

---

# Required Aggregate Contracts

Identify the Aggregate Technical Specifications required to implement the approved workflow.

Every participating Aggregate SHALL reference its approved Aggregate Technical Specification.

The Application Service SHALL invoke only approved Aggregate public contracts.

Aggregate contracts SHALL NOT be invented, extended or reinterpreted.

---

# Implementation Scope

Implementation Scope defines the software artifacts produced by the Story.

Typical outputs include:

- Application Service;
- Supporting Tests; and
- Story README (when approved).

Implementation Scope authorizes what shall be implemented.

Write Scope authorizes where implementation may occur.

---

# Engineering Contract

The Engineering Contract defines the implementation boundary for the current Story.

The Developer SHALL implement only the functionality and artifacts explicitly authorized by this contract.

If implementation requires modification outside this contract, implementation SHALL stop and clarification SHALL be requested.

---

# Context Scope

The Context Scope defines every engineering artifact provided to understand the approved workflow and implement the Application Service.

Artifacts within the Context Scope MAY be read and analyzed during implementation.

Unless explicitly included within the approved Write Scope, Context Scope artifacts SHALL NOT be modified.

The Context Scope SHOULD include:

- participating Application Services;
- participating Aggregates;
- Aggregate Supporting Types;
- corresponding unit tests;
- approved Technical Specifications;
- Business Workflow documentation;
- Business Rules; and
- other approved engineering documentation required by the Story.

The objective of the Context Scope is to minimize implementation ambiguity while preserving explicit implementation authorization.

---

# Working Source

The Story Package SHALL contain the current approved production implementation of every source artifact included within the Context Scope.

These source files become the working implementation for the Story.

The Developer SHALL evolve the working implementation rather than recreate it.

Working source SHALL be copied from the approved production implementation when the Story Package is created.

---

# Working Tests

The Story Package SHALL contain the corresponding approved production tests for every source artifact included within the Context Scope.

Existing tests SHALL be preserved unless modification is explicitly required by the approved Story.

Additional tests SHALL be introduced only where necessary to validate the approved workflow.

---

# Write Scope

The Developer MAY create or modify ONLY the approved artifacts listed by the Story.

Artifacts included within the Context Scope are NOT automatically authorized for modification.

## Source

```text
source/<ApplicationService>.java
```

## Tests

```text
tests/<ApplicationService>Test.java
```

## Documentation

```text
README.md
```

Artifacts not explicitly listed SHALL NOT be modified or created.

Implementation permission SHALL NOT be inferred from the presence of an artifact within the Context Scope.

---

# Output Locations

The Story SHALL define the approved Output Location for every generated artifact.

Only approved Output Locations may be modified.

---

# Authoritative Engineering Artifacts

Every Story SHALL identify the engineering artifacts governing implementation.

Typical artifacts include:

- Engineering Constitution;
- Application Service Developer Prompt;
- Business Workflow;
- Aggregate Technical Specifications;
- Software Architecture; and
- approved reference implementations (optional).

Only approved engineering artifacts SHALL govern implementation.

---

# Acceptance Criteria

Acceptance Criteria define the observable behaviour required for Story completion.

Acceptance Criteria SHALL be:

- observable;
- measurable;
- testable; and
- implementation-independent.

Acceptance Criteria SHALL verify workflow coordination rather than Aggregate behaviour.

---

# Out of Scope

Explicitly identify functionality intentionally excluded from the Story.

Typical examples include:

- Aggregate implementation;
- Aggregate business rules;
- persistence implementation;
- REST APIs;
- infrastructure;
- authentication;
- optimization; and
- future extensibility.

Out-of-scope functionality SHALL NOT be implemented.

---

# Story README

When approved by the Story, the implementation SHALL generate a README describing the completed implementation.

The README documents implementation outcomes.

It SHALL NOT redefine approved specifications, architecture or business behaviour.

---

# Completion Checklist

Before marking the Story complete, verify:

- approved workflow implemented;
- approved Aggregate contracts preserved;
- business ownership preserved;
- implementation remains within Story scope;
- only approved artifacts have been modified or created;
- only approved Output Locations have been used;
- no undocumented assumptions introduced;
- no Aggregate contracts invented, extended or reinterpreted;
- existing tests continue to pass;
- required automated tests generated; and
- no unrelated functionality introduced.

---

# Story Design Principles

Application Service Story Packages SHOULD:

- minimize implementation ambiguity;
- define workflow coordination explicitly;
- preserve Aggregate ownership;
- maximize implementation clarity;
- establish explicit implementation authorization; and
- discourage speculative implementation.

---

# Common Anti-Patterns

Poor Application Service Stories SHOULD NOT:

- omit participating Aggregates;
- omit Aggregate contracts;
- redefine Aggregate behaviour;
- redefine business rules;
- modify artifacts outside the approved Write Scope;
- rely upon undocumented assumptions;
- introduce speculative extensibility; or
- implement future Stories.

---

# Story Flow

```text
Business Workflow
        │
        ▼
Application Service Story Package
        │
        ▼
Aggregate Technical Specifications
        │
        ▼
Application Service Developer Prompt
        │
        ▼
Implementation
```

The Story Package serves as the approved implementation contract between Product Engineering and AI Engineering.

---

# Evolution

This template evolves through practical implementation experience.

Future revisions SHALL preserve the separation between:

- implementation authorization (Story); and
- implementation guidance (ImplementationGuide).

New sections SHALL be introduced only when implementation evidence demonstrates they reduce ambiguity or improve implementation quality.

---

# Version History

| Version | Date | Description |
|----------|------|-------------|
| 1.0.0 | 2026-07-18 | Initial Application Service Story Package template. |
| 1.1.0 | 2026-07-27 | Introduced Context Scope, Working Source and Working Tests. Moved Implementation Strategy to ImplementationGuide.md, clarifying the separation between implementation authorization and implementation guidance. |

---

# Approval

**Status:** Approved

## Approved By

- Product Owner
- Chief Architect

## Approval Date

2026-07-27