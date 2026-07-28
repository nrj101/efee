# Aggregate Enhancement Story Package Template

```yaml
---
document_id: AI-TPL-002
title: Aggregate Enhancement Story Package Template
version: 1.1.0
status: Approved

owner: Product Owner
reviewer: Chief Architect

created: 2026-07-27
last_updated: 2026-07-27

related_documents:
  - Aggregate_Story_Package_Template.md
  - ../constitution/Engineering-Constitution.md
  - ../README.md
---
```

---

# Purpose

This document defines the standard Story Package structure for implementing approved enhancements to existing Aggregate implementations.

Aggregate Enhancement Story Packages extend the standard Story Package Template by introducing engineering guidance specific to evolving existing production implementations.

Unless explicitly overridden by this document, all requirements defined by the Story Package Template remain applicable.

---

# Applicability

This template SHALL be used when a Story enhances an existing Aggregate implementation.

Typical examples include:

- new Aggregate behaviour;
- additional business operations;
- business rule extensions;
- lifecycle enhancements;
- supporting type additions;
- business invariant extensions.

This template SHALL NOT be used for:

- new Aggregate implementation;
- Application Service implementation;
- Domain Service implementation;
- Engineering Review Stories.

---

# Enhancement Philosophy

Aggregate Enhancement Stories evolve previously approved Aggregate implementations.

The objective is to introduce approved business behaviour while preserving:

- previously approved behaviour;
- Aggregate ownership;
- business invariants;
- lifecycle integrity;
- architectural consistency.

Enhancement Stories SHALL extend existing implementations rather than recreate them.

---

# Relationship to the Story Package Template

Aggregate Enhancement Story Packages inherit the complete structure defined by the Story Package Template.

The following Story sections remain mandatory:

- Story Metadata
- Business Objective
- Scope
- Implementation Scope
- Engineering Contract
- Context Scope
- Write Scope
- Output Locations
- Dependencies
- Acceptance Criteria
- Out of Scope
- Implementation Notes
- Completion Checklist

This document introduces additional engineering requirements specific to enhancement-based implementation.

---

# Context Scope

The Context Scope defines every engineering artifact provided to understand the Aggregate and implement the approved enhancement.

Artifacts within the Context Scope MAY be read and analyzed during implementation.

Unless explicitly included within the approved Write Scope, Context Scope artifacts SHALL NOT be modified.

The Context Scope SHOULD include:

- the complete Aggregate implementation;
- Aggregate-owned Supporting Types;
- Aggregate lifecycle components;
- corresponding unit tests;
- approved Technical Specifications;
- SupportingTypes.md;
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

Additional tests SHALL be introduced only where necessary to validate the approved enhancement.

---

# Enhancement Write Scope

The approved Write Scope defines the only artifacts that MAY be modified.

Artifacts included within the Context Scope are NOT automatically authorized for modification.

Within the approved Write Scope, the Developer SHALL:

- preserve existing approved behaviour;
- preserve existing public interfaces;
- preserve Aggregate ownership;
- preserve business invariants;
- preserve lifecycle integrity;
- introduce only Story-approved behaviour;
- minimize implementation changes.

Artifacts outside the approved Write Scope SHALL NOT be modified.

The Developer SHALL NOT infer modification permission from the presence of an artifact within the Context Scope.

---

# Enhancement Engineering Principles

## Minimal Change Principle

The Developer SHALL introduce the smallest practical implementation changes required to satisfy the approved Story.

---

## Preservation Principle

Previously approved behaviour SHALL remain unchanged unless explicitly modified by the approved Story.

---

## Locality Principle

Implementation changes SHOULD remain localized to the smallest practical portion of the implementation.

Unrelated implementation SHALL remain unchanged.

---

## Refactoring Principle

Unrelated refactoring SHALL NOT be performed.

Code SHALL NOT be reorganized, renamed or simplified unless explicitly required by the approved Story.

---

## Formatting Principle

Existing implementation organization, ordering and formatting SHOULD be preserved.

Formatting changes SHALL be limited to those necessary to support the approved implementation.

---

## Architectural Consistency Principle

Aggregate ownership SHALL remain unchanged.

Enhancements SHALL preserve the approved Software Architecture.

No new architectural responsibilities SHALL be introduced unless explicitly authorized.

---

# Supporting Types

Supporting Domain Types MAY be introduced when explicitly approved by the Story.

New Supporting Types SHALL:

- remain owned by the implementing Aggregate;
- preserve Aggregate encapsulation;
- comply with SupportingTypes.md;
- avoid introducing new business concepts beyond the approved Story scope.

---

# Story Package Workflow

```text
Approved Story
        │
        ▼
Create Story Package
        │
        ▼
Copy Approved Production Source
        │
        ▼
Copy Approved Production Tests
        │
        ▼
Implement Approved Enhancement
        │
        ▼
Engineering Review
        │
        ▼
Merge Approved Changes
```

---

# Implementation Notes

Implementation Notes provide implementation guidance specific to the current Story.

Unlike the Engineering Contract, Implementation Notes do not authorize additional implementation scope.

Implementation Notes SHOULD provide guidance on:

- implementation approach;
- engineering considerations;
- preservation of existing behaviour;
- validation guidance;
- implementation sequencing; and
- Story-specific engineering recommendations.

Implementation Notes SHALL NOT:

- redefine Business Requirements;
- redefine Acceptance Criteria;
- expand the approved Write Scope;
- authorize additional implementation; or
- contradict the approved Story.

---

# Completion Checklist Additions

Before marking the Story complete, additionally verify:

- previously approved behaviour has been preserved;
- implementation changes remain localized;
- unrelated implementation has not been modified;
- existing business invariants remain satisfied;
- Aggregate ownership remains unchanged;
- existing tests continue to pass;
- new tests validate only the approved enhancement;
- implementation introduces no speculative functionality.

---

# Story Design Principles

Aggregate Enhancement Story Packages SHOULD:

- preserve previously approved behaviour;
- minimize implementation changes;
- maximize implementation traceability;
- minimize unrelated code modifications;
- preserve architectural consistency;
- remain implementation-independent;
- discourage speculative enhancement.

---

# Common Anti-Patterns

Aggregate Enhancement Stories SHOULD NOT:

- recreate existing implementations;
- perform unrelated refactoring;
- reorganize implementation for stylistic reasons;
- introduce undocumented behaviour;
- modify artifacts outside the approved Write Scope;
- implement future Stories;
- introduce speculative extensibility.

---

# Evolution

This template extends the Story Package Template using lessons learned from enhancement-based implementation.

Future revisions SHALL preserve the principle of minimal implementation change while incorporating validated engineering improvements.

---

# Version History

| Version | Date | Description |
|----------|------|-------------|
| 1.0.0 | 2026-07-27 | Initial Aggregate Enhancement Story Package template introducing Context Scope, Working Source, Working Tests and minimal-change implementation philosophy for evolving approved Aggregate implementations. |
| 1.1.0 | 2026-07-27 | Introduced Implementation Notes to consolidate lightweight implementation guidance within the Story Package, eliminating the need for a separate ImplementationGuide.md for Aggregate Enhancement Stories. |

---

# Approval

**Status:** Approved

## Approved By

- Product Owner
- Chief Architect

## Approval Date

2026-07-27