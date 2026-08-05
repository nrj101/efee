Aggregate Enhancement Stories do not require ImplementationGuide.md

Aggregate Enhancement Stories start with the existing approved "production" code, and follow a new type of Story template.

Add "template" heading to each of the Story.md metadata, so that we know what type of story is this, and what template it was created from.

Payment Allocation Supporting Type update to match software domain model <=> Obligation Line 

Whenever the Software Domain Model and a Technical Specification describe the same Supporting Type, the Software Domain Model is the authoritative semantic definition. The Technical Specification SHALL refine that definition into an implementation contract and SHALL remain semantically equivalent.

When a Story introduces a new Supporting Type approved by the Software Domain Model or SupportingTypes.md, the Story SHALL explicitly authorize creation of the corresponding source file and unit test within the Write Scope.

Whenever an approved specification changes in a way that requires updating an existing implementation without introducing a new business capability, create a new Story whose sole purpose is to synchronize the implementation with the latest approved specifications.


AI Prompt instruction to preserve existing production code whenever doubt in terminology or naming convention:

Synchronization Stories are conservative.

The objective is to minimize implementation churn.

Preserve existing production behavior wherever possible.

Do not remove implementation unless there is explicit evidence that the
behavior has become invalid.

When multiple interpretations are possible, prefer the interpretation
that preserves existing implementation.

Unless an approved specification explicitly deprecates or removes this operation, please preserve the existing API. Synchronization stories should minimize implementation churn and avoid removing behavior without direct specification support.

When removing existing implementation during synchronization, the implementation SHOULD identify the approving specification (or version history) that authorizes the removal.

===========

Implementation Summary

Modified artifacts

✓ FeeObligation.java

✓ FeeObligationTest.java

Reviewed but unchanged

• ObligationLine.java

• FeeObligationLifecycle.java

• ObligationLineTest.java

• FeeObligationLifecycleTest.java

This gives reviewers immediate visibility into what actually changed without having to inspect the diff. It's a useful enhancement for future Aggregate Enhancement Stories where many files are in scope but only a few require updates.

============

Add to engineering constitution:

## Architecture Preservation Rule

The synchronized production implementation is the authoritative engineering baseline.

Story implementations SHALL extend that baseline rather than redesign it.

An AI implementation SHALL NOT introduce:

- new architectural layers
- repository abstractions
- dependency injection
- framework-specific patterns
- infrastructure
- factories
- adapters
- transaction management
- persistence implementations

unless those artifacts already exist in the synchronized production implementation or are explicitly authorized by the Story.

When a Story references future architecture conceptually (for example "repository" or "transaction"), the implementation SHALL preserve the current architecture and identify any unsupported requirements rather than inventing missing infrastructure.


=========

Before approving a Story, perform a Specification Gap Review.

===========

Story Packages do not produce ImplementationGuide.md. Implementation Guides are engineering input documents used during implementation and are not Story deliverables. Story outputs document implementation decisions exclusively through README.md.

=======

Replace the console menu with a richer CLI framework (e.g., Picocli) if the number of demo scenarios grows.
Add additional predefined scenarios (multiple payments, year-end rollover, scholarship, etc.) that reuse DemoScenarioFactory.
Add the ability to load a DemoScenario from JSON/YAML so business users can execute custom scenarios without recompiling.
Add colored console output (optional) when you decide to improve the presentation layer.

