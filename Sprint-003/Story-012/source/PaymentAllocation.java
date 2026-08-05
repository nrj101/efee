/*
 * Reference Implementation:
 * Sprint-003 / Story-011
 */

package com.efee.domain.feeobligation;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

/**
 * Immutable Supporting Type representing a single Payment Allocation
 * made against a specific Obligation Line of a Fee Obligation.
 */
public final class PaymentAllocation {

    private final String paymentIdentifier;
    private final String obligationLineIdentifier;
    private final BigDecimal allocatedAmount;
    private final Instant allocationTimestamp;
    private final String allocationReason;

    public PaymentAllocation(
            String paymentIdentifier,
            String obligationLineIdentifier,
            BigDecimal allocatedAmount,
            Instant allocationTimestamp,
            String allocationReason) {

        validateIdentifier(
                paymentIdentifier,
                "Payment Identifier");

        validateIdentifier(
                obligationLineIdentifier,
                "Obligation Line Identifier");

        validateAmount(allocatedAmount);

        if (allocationTimestamp == null) {

            throw new IllegalArgumentException(
                    "Allocation Timestamp cannot be null.");
        }

        this.paymentIdentifier = paymentIdentifier;
        this.obligationLineIdentifier = obligationLineIdentifier;
        this.allocatedAmount = allocatedAmount;
        this.allocationTimestamp = allocationTimestamp;
        this.allocationReason = allocationReason;
    }

    public String getPaymentIdentifier() {
        return paymentIdentifier;
    }

    public String getObligationLineIdentifier() {
        return obligationLineIdentifier;
    }

    public BigDecimal getAllocatedAmount() {
        return allocatedAmount;
    }

    public Instant getAllocationTimestamp() {
        return allocationTimestamp;
    }

    public String getAllocationReason() {
        return allocationReason;
    }

    private void validateIdentifier(
            String identifier,
            String fieldName) {

        if (identifier == null || identifier.isBlank()) {
            throw new IllegalArgumentException(
                    fieldName + " cannot be null or blank.");
        }
    }

    private void validateAmount(BigDecimal amount) {

        if (amount == null) {

            throw new IllegalArgumentException(
                    "Allocated Amount cannot be null.");
        }

        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Allocated Amount cannot be negative.");
        }
    }

    @Override
    public boolean equals(Object object) {

        if (this == object) {
            return true;
        }

        if (!(object instanceof PaymentAllocation other)) {
            return false;
        }

        return Objects.equals(
                        paymentIdentifier,
                        other.paymentIdentifier)
                && Objects.equals(
                        obligationLineIdentifier,
                        other.obligationLineIdentifier)
                && Objects.equals(
                        allocatedAmount,
                        other.allocatedAmount)
                && Objects.equals(
                        allocationTimestamp,
                        other.allocationTimestamp)
                && Objects.equals(
                        allocationReason,
                        other.allocationReason);
    }

    @Override
    public int hashCode() {

        return Objects.hash(
                paymentIdentifier,
                obligationLineIdentifier,
                allocatedAmount,
                allocationTimestamp,
                allocationReason);
    }

    @Override
    public String toString() {

        return "PaymentAllocation{" +
                "paymentIdentifier='" + paymentIdentifier + '\'' +
                ", obligationLineIdentifier='" + obligationLineIdentifier + '\'' +
                ", allocatedAmount=" + allocatedAmount +
                ", allocationTimestamp=" + allocationTimestamp +
                ", allocationReason='" + allocationReason + '\'' +
                '}';
    }

}