# STORY-013 — Payment Service — Payment Allocation

## Orchestration Implemented

The `PaymentService` has been extended to coordinate the delegation of payment allocations against outstanding student fee obligation lines. This application-level service coordinates the validation of eligibility preconditions, aggregates collaboration, and invokes domain-level operations without implementing business logic or duplicating internal validations.

## Files Modified/Created

- `/Sprint-003/Story-013/source/PaymentService.java`: Extended with the `allocatePayment(...)` method coordinating aggregate eligibility verification and delegating state mutations to the aggregate roots. To preserve the stateless architectural baseline of Story-008, no additional constructors, fields, or Spring annotations are added.
- `/Sprint-003/Story-013/tests/PaymentServiceTest.java`: Extended to preserve all original recorded/realised test cases and added robust tests verifying successful allocation workflows, lifecycle eligibility failures, and aggregate validation rejects.


## Architectural Decisions

- **Stateless Flow Coordination**: Because the underlying repository and database transaction layers do not yet exist, the application service remains stateless. The `Payment` and `FeeObligation` aggregate instances are passed directly as parameters to prevent inventing unapproved abstractions. The current synchronized implementation intentionally accepts Aggregate instances as method parameters because repository abstractions and persistence infrastructure have not yet been introduced into the production architecture. This implementation preserves the synchronized architectural baseline established by Story-008 and avoids introducing speculative infrastructure.

- **Strict Boundary Preservation**: Financial calculations, outstanding balance derivations, and target line matching remain exclusively owned and executed by the participating Aggregate Roots.
- **Backward Compatibility**: Preserves the existing public API while extending the service with the approved allocatePayment(...) operation. The class continues to rely on the implicit default constructor and remains free of additional state or infrastructure dependencies.

## Tests Added or Updated

- `PaymentServiceTest.java`: Updated to incorporate testing the new allocation coordination logic under both happy-path and defensive-exception scenarios.

## Limitations

- Repository-based Aggregate retrieval,
- Persistent storage coordination,
- Database transaction management, and
- Messaging integration remain outside the scope of this Story.

## Deviations

- None.