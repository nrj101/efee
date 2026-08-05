# STORY-012 — Fee Obligation Discount Application

## Enhancement Implemented

The Fee Obligation implementation has been extended to support the application of approved discounts against specific obligation lines of a fee obligation. This implementation enables authorised financial concessions to progressively settle outstanding balances while preserving Financial Truth, Aggregate ownership, and established business invariants.

This implementation extends the current production code established by Story-011, meaning that both Payment Allocation and Discount Application coexist and operate harmoniously to derive the aggregate outstanding status.

## Files Modified/Created

- `/Sprint-003/Story-012/source/FeeObligation.java`: Extended to declare, initialize, and maintain the collection of `AppliedDiscount` instances. Updated the state calculation logic to derive `outstandingAmount` based on initial obligations minus both applied discounts and payment allocations.
- `/Sprint-003/Story-012/source/AppliedDiscount.java`: Created as an immutable supporting value type containing discount identifiers, targeted obligation line identifiers, applied amounts, application timestamps, and optional reasons. It strictly implements the constructor contract and getters defined by `SupportingTypes.md`.
- `/Sprint-003/Story-012/tests/FeeObligationTest.java`: Extended the test suite to preserve all Payment Allocation tests from Story-011 and add tests for tracking, validating, and ensuring the harmonious coexistence of both payment allocations and applied discounts.
- `/Sprint-003/Story-012/tests/AppliedDiscountTest.java`: Created to verify constructor validations, value-based equality, exceptions for negative or null values, and formatting parameters.

## Architectural Decisions

- **State Derivation Model**: The `outstandingAmount` field remains a strictly derived attribute, calculated automatically by subtracting the cumulative amount of both applied discounts and payment allocations from the total amount of obligation lines. This prevents stale variables and state corruption.
- **Line-Level Coexistence Validation**: The outstanding balance of an Obligation Line is derived from the original obligation amount reduced by any approved Discounts and realised Payment Allocations. This ensures that:
  - Applying a discount decreases the outstanding amount available for subsequent payments.
  - Allocating a payment decreases the outstanding amount available for subsequent discounts.
  - The outstanding balance on any target line (or the aggregate as a whole) never becomes negative.
- **Preserved Existing Terminology**: Avoided refactoring or renaming any fields, classes, or APIs from the synchronized Story-010 and Story-011 production releases, ensuring stability across the model.

## Tests Added or Updated

- `FeeObligationTest.java`: Extended to include all Payment Allocation tests alongside comprehensive coexistence validations.
- `AppliedDiscountTest.java`: Added comprehensive validation and equality checks for the supporting type.

## Limitations

- This sprint version of the `FeeObligation` does not currently handle application-service orchestration, persistence frameworks, or message bus routing. These areas remain out of scope for the current design phase.

## Deviations

- None.