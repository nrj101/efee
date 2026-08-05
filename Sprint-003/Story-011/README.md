# STORY-011 — Fee Obligation Payment Allocation

## Enhancement Implemented

The Fee Obligation implementation has been extended to support the allocation of realised payments against specific obligation lines of a fee obligation. This implementation enables students' financial responsibilities to progressively settle their outstanding balances while strictly preserving Financial Truth, Aggregate ownership, and established business invariants.

The implementation introduces the approved `PaymentAllocation` supporting type and integrates it cleanly into the lifecycle and state management of the `FeeObligation` aggregate root in accordance with `SupportingTypes.md`.

## Files Modified/Created

- `/Sprint-003/Story-011/source/FeeObligation.java`: Extended to declare, initialize, and maintain the collection of `PaymentAllocation` instances. Updated the state calculation logic to derive `outstandingAmount` based on initial obligations minus applied payment allocations, and implemented the core `allocatePayment(PaymentAllocation)` domain operation.
- `/Sprint-003/Story-011/source/PaymentAllocation.java`: Created as an immutable supporting value type containing payment identifiers, targeted obligation line identifiers, allocated amounts, allocation timestamps, and optional reasons. It strictly implements the constructor contract and getters defined by `SupportingTypes.md`.
- `/Sprint-003/Story-011/tests/FeeObligationTest.java`: Expanded the existing test suite to assert successful payment allocations, accumulation of multiple payments, balance settlement, retired lifecycle restrictions, target validation, and immutability checks on the payment allocations list.
- `/Sprint-003/Story-011/tests/PaymentAllocationTest.java`: Created to verify constructor validations, value-based equality, exceptions for negative or null values, and formatting parameters.

## Architectural Decisions

- **State Derivation Model**: The `outstandingAmount` field remains a strictly derived attribute, calculated automatically by subtracting the cumulative amount of payment allocations from the total amount of obligation lines. This prevents stale variables and state corruption.
- **Line-Level Allocation Validation**: The `allocatePayment` operation verifies that:
  - The aggregate remains in the active state.
  - The target obligation line reference exists in the aggregate boundary.
  - The allocated amount to any single line does not exceed that specific line's outstanding amount.
- **Preserved Existing Terminology**: Avoided refactoring or renaming any fields, classes, or APIs from the synchronized Story-010 baseline, ensuring stability across the model.

## Tests Added or Updated

- `FeeObligationTest.java`: Added tests for tracking and validating payment allocations.
- `PaymentAllocationTest.java`: Added comprehensive validation and equality checks for the supporting type.

## Limitations

- This sprint version of the `FeeObligation` does not currently handle discounts, application-service orchestration, persistence frameworks, or message bus routing. These areas remain out of scope for the current design phase.

## Deviations

- None.