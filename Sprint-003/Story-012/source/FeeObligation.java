/*
 * Reference Implementation:
 * Sprint-001 / Story-005
 * Synchronized: Sprint-003 / Story-010
 * Extended: Sprint-003 / Story-011 
 * Extended: Sprint-003 / Story-012 
 */

package com.efee.domain.feeobligation;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * Aggregate Root representing a Student's financial responsibility
 * for an Academic Year.
 */
public class FeeObligation {

    private final String feeObligationIdentifier;
    private final String studentIdentifier;
    private final String academicYearIdentifier;
    private final String feeStructureIdentifier;

    private final List<ObligationLine> obligationLines;
    private final List<PaymentAllocation> paymentAllocations;
    private final List<AppliedDiscount> appliedDiscounts;

    /**
     * Derived Aggregate state.
     *
     * This value is derived from the Aggregate's owned financial facts
     * (Obligation Lines) minus payment allocations and applied discounts.
     */
    private BigDecimal outstandingAmount;

    private FeeObligationLifecycle lifecycleState;

    public FeeObligation(
            String feeObligationIdentifier,
            String studentIdentifier,
            String academicYearIdentifier,
            String feeStructureIdentifier,
            List<ObligationLine> obligationLines) {

        validateIdentifier(
                feeObligationIdentifier,
                "Fee Obligation Identifier");

        validateIdentifier(
                studentIdentifier,
                "Student Identifier");

        validateIdentifier(
                academicYearIdentifier,
                "Academic Year Identifier");

        validateIdentifier(
                feeStructureIdentifier,
                "Fee Structure Identifier");

        validateObligationLines(obligationLines);

        this.feeObligationIdentifier = feeObligationIdentifier;
        this.studentIdentifier = studentIdentifier;
        this.academicYearIdentifier = academicYearIdentifier;
        this.feeStructureIdentifier = feeStructureIdentifier;

        this.obligationLines = new ArrayList<>(obligationLines);
        this.paymentAllocations = new ArrayList<>();
        this.appliedDiscounts = new ArrayList<>();

        this.outstandingAmount = calculateOutstandingAmount();

        this.lifecycleState = FeeObligationLifecycle.ACTIVE;
    }

    public void allocatePayment(PaymentAllocation paymentAllocation) {

        ensureActive();

        if (paymentAllocation == null) {

            throw new IllegalArgumentException(
                    "Payment Allocation cannot be null.");
        }

        validateNewPaymentAllocation(paymentAllocation);

        this.paymentAllocations.add(paymentAllocation);
        this.outstandingAmount = calculateOutstandingAmount();
    }

    public void applyDiscount(AppliedDiscount appliedDiscount) {

        ensureActive();

        if (appliedDiscount == null) {

            throw new IllegalArgumentException(
                    "Applied Discount cannot be null.");
        }

        validateNewAppliedDiscount(appliedDiscount);

        this.appliedDiscounts.add(appliedDiscount);
        this.outstandingAmount = calculateOutstandingAmount();
    }

    public void retire() {

        ensureActive();

        this.lifecycleState = FeeObligationLifecycle.RETIRED;
    }

    public String getFeeObligationIdentifier() {
        return feeObligationIdentifier;
    }

    public String getStudentIdentifier() {
        return studentIdentifier;
    }

    public String getAcademicYearIdentifier() {
        return academicYearIdentifier;
    }

    public String getFeeStructureIdentifier() {
        return feeStructureIdentifier;
    }

    public List<ObligationLine> getObligationLines() {
        return List.copyOf(obligationLines);
    }

    public List<PaymentAllocation> getPaymentAllocations() {
        return List.copyOf(paymentAllocations);
    }

    public List<AppliedDiscount> getAppliedDiscounts() {
        return List.copyOf(appliedDiscounts);
    }

    public BigDecimal getOutstandingAmount() {
        return outstandingAmount;
    }

    public FeeObligationLifecycle getLifecycleState() {
        return lifecycleState;
    }

    private BigDecimal calculateOutstandingAmount() {

        BigDecimal totalObligations = BigDecimal.ZERO;
        for (ObligationLine obligationLine : obligationLines) {
            totalObligations = totalObligations.add(obligationLine.getAmount());
        }

        BigDecimal totalAllocations = BigDecimal.ZERO;
        for (PaymentAllocation allocation : paymentAllocations) {
            totalAllocations = totalAllocations.add(allocation.getAllocatedAmount());
        }

        BigDecimal totalDiscounts = BigDecimal.ZERO;
        for (AppliedDiscount discount : appliedDiscounts) {
            totalDiscounts = totalDiscounts.add(discount.getAppliedAmount());
        }

        return totalObligations.subtract(totalAllocations).subtract(totalDiscounts);
    }

    private BigDecimal calculateLineOutstanding(String obligationLineIdentifier) {

        BigDecimal lineTotal = BigDecimal.ZERO;
        for (ObligationLine line : obligationLines) {
            if (line.getObligationLineIdentifier().equals(obligationLineIdentifier)) {
                lineTotal = line.getAmount();
                break;
            }
        }

        BigDecimal allocatedToLine = BigDecimal.ZERO;
        for (PaymentAllocation allocation : paymentAllocations) {
            if (allocation.getObligationLineIdentifier().equals(obligationLineIdentifier)) {
                allocatedToLine = allocatedToLine.add(allocation.getAllocatedAmount());
            }
        }

        BigDecimal appliedToLine = BigDecimal.ZERO;
        for (AppliedDiscount discount : appliedDiscounts) {
            if (discount.getObligationLineIdentifier().equals(obligationLineIdentifier)) {
                appliedToLine = appliedToLine.add(discount.getAppliedAmount());
            }
        }

        return lineTotal.subtract(allocatedToLine).subtract(appliedToLine);
    }

    private void ensureActive() {

        if (lifecycleState == FeeObligationLifecycle.RETIRED) {

            throw new IllegalStateException(
                    "Fee Obligation has already been retired.");
        }
    }

    private void validateIdentifier(
            String identifier,
            String fieldName) {

        if (identifier == null || identifier.isBlank()) {

            throw new IllegalArgumentException(
                    fieldName + " cannot be null or blank.");
        }
    }

    private void validateObligationLines(
            List<ObligationLine> obligationLines) {

        if (obligationLines == null) {

            throw new IllegalArgumentException(
                    "Obligation Lines cannot be null.");
        }

        if (obligationLines.isEmpty()) {

            throw new IllegalArgumentException(
                    "At least one Obligation Line is required.");
        }

        Set<String> identifiers = new HashSet<>();

        for (ObligationLine obligationLine : obligationLines) {

            if (obligationLine == null) {

                throw new IllegalArgumentException(
                        "Obligation Line cannot be null.");
            }

            if (!identifiers.add(
                    obligationLine.getObligationLineIdentifier())) {

                throw new IllegalArgumentException(
                        "Duplicate Obligation Line Identifier: "
                                + obligationLine.getObligationLineIdentifier());
            }
        }
    }

    private void validateNewPaymentAllocation(
            PaymentAllocation paymentAllocation) {

        if (paymentAllocations.contains(paymentAllocation)) {

            throw new IllegalArgumentException(
                    "Duplicate Payment Allocation.");
        }

        boolean targetLineExists = false;
        for (ObligationLine line : obligationLines) {
            if (line.getObligationLineIdentifier().equals(paymentAllocation.getObligationLineIdentifier())) {
                targetLineExists = true;
                break;
            }
        }

        if (!targetLineExists) {
            throw new IllegalArgumentException(
                    "Target Obligation Line " + paymentAllocation.getObligationLineIdentifier()
                            + " does not exist in this Fee Obligation.");
        }

        BigDecimal lineOutstanding =
                calculateLineOutstanding(
                        paymentAllocation.getObligationLineIdentifier());

        if (paymentAllocation.getAllocatedAmount()
                .compareTo(lineOutstanding) > 0) {
            throw new IllegalArgumentException(
                    "Allocated amount exceeds the outstanding amount of the target Obligation Line.");
        }
    }

    private void validateNewAppliedDiscount(
            AppliedDiscount appliedDiscount) {

        if (appliedDiscounts.contains(appliedDiscount)) {

            throw new IllegalArgumentException(
                    "Duplicate Applied Discount.");
        }

        boolean targetLineExists = false;
        for (ObligationLine line : obligationLines) {
            if (line.getObligationLineIdentifier().equals(appliedDiscount.getObligationLineIdentifier())) {
                targetLineExists = true;
                break;
            }
        }

        if (!targetLineExists) {
            throw new IllegalArgumentException(
                    "Target Obligation Line " + appliedDiscount.getObligationLineIdentifier()
                            + " does not exist in this Fee Obligation.");
        }

        BigDecimal lineOutstanding =
                calculateLineOutstanding(
                        appliedDiscount.getObligationLineIdentifier());

        if (appliedDiscount.getAppliedAmount()
                .compareTo(lineOutstanding) > 0) {
            throw new IllegalArgumentException(
                    "Applied discount amount exceeds the outstanding amount of the target Obligation Line.");
        }
    }

    @Override
    public boolean equals(Object object) {

        if (this == object) {
            return true;
        }

        if (!(object instanceof FeeObligation other)) {
            return false;
        }

        return Objects.equals(
                feeObligationIdentifier,
                other.feeObligationIdentifier);
    }

    @Override
    public int hashCode() {

        return Objects.hash(feeObligationIdentifier);
    }

    @Override
    public String toString() {

        return "FeeObligation{" +
                "feeObligationIdentifier='" + feeObligationIdentifier + '\'' +
                ", studentIdentifier='" + studentIdentifier + '\'' +
                ", academicYearIdentifier='" + academicYearIdentifier + '\'' +
                ", feeStructureIdentifier='" + feeStructureIdentifier + '\'' +
                ", obligationLines=" + obligationLines +
                ", paymentAllocations=" + paymentAllocations +
                ", appliedDiscounts=" + appliedDiscounts +
                ", outstandingAmount=" + outstandingAmount +
                ", lifecycleState=" + lifecycleState +
                '}';
    }

}