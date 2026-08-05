/*
 * Reference Implementation:
 * Sprint-003 / Story-012
 */

package com.efee.domain.feeobligation;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

/**
 * Immutable Supporting Type representing a single Applied Discount
 * made against a specific Obligation Line of a Fee Obligation.
 */
public final class AppliedDiscount {

    private final String discountIdentifier;
    private final String obligationLineIdentifier;
    private final BigDecimal appliedAmount;
    private final Instant applicationTimestamp;
    private final String applicationReason;

    public AppliedDiscount(
            String discountIdentifier,
            String obligationLineIdentifier,
            BigDecimal appliedAmount,
            Instant applicationTimestamp,
            String applicationReason) {

        validateIdentifier(
                discountIdentifier,
                "Discount Identifier");

        validateIdentifier(
                obligationLineIdentifier,
                "Obligation Line Identifier");

        validateAmount(appliedAmount);

        if (applicationTimestamp == null) {
            throw new IllegalArgumentException(
                    "Application Timestamp cannot be null.");
        }

        this.discountIdentifier = discountIdentifier;
        this.obligationLineIdentifier = obligationLineIdentifier;
        this.appliedAmount = appliedAmount;
        this.applicationTimestamp = applicationTimestamp;
        this.applicationReason = applicationReason;
    }

    public String getDiscountIdentifier() {
        return discountIdentifier;
    }

    public String getObligationLineIdentifier() {
        return obligationLineIdentifier;
    }

    public BigDecimal getAppliedAmount() {
        return appliedAmount;
    }

    public Instant getApplicationTimestamp() {
        return applicationTimestamp;
    }

    public String getApplicationReason() {
        return applicationReason;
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
                    "Applied Amount cannot be null.");
        }

        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Applied Amount cannot be negative.");
        }
    }

    @Override
    public boolean equals(Object object) {

        if (this == object) {
            return true;
        }

        if (!(object instanceof AppliedDiscount other)) {
            return false;
        }

        return Objects.equals(
                discountIdentifier,
                other.discountIdentifier)
                && Objects.equals(
                obligationLineIdentifier,
                other.obligationLineIdentifier)
                && Objects.equals(
                appliedAmount,
                other.appliedAmount)
                && Objects.equals(
                applicationTimestamp,
                other.applicationTimestamp)
                && Objects.equals(
                applicationReason,
                other.applicationReason);
    }

    @Override
    public int hashCode() {

        return Objects.hash(
                discountIdentifier,
                obligationLineIdentifier,
                appliedAmount,
                applicationTimestamp,
                applicationReason);
    }

    @Override
    public String toString() {

        return "AppliedDiscount{" +
                "discountIdentifier='" + discountIdentifier + '\'' +
                ", obligationLineIdentifier='" + obligationLineIdentifier + '\'' +
                ", appliedAmount=" + appliedAmount +
                ", applicationTimestamp=" + applicationTimestamp +
                ", applicationReason='" + applicationReason + '\'' +
                '}';
    }

}