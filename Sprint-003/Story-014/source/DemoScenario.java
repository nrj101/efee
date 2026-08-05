package com.efee.application.demo;

import java.math.BigDecimal;

/**
 * Immutable data object representing a demonstration scenario.
 *
 * <p>
 * This object contains all user-provided (or default) inputs required
 * to execute the Functional MVP workflow. It intentionally contains
 * no business behaviour.
 */
public record DemoScenario(

        String studentIdentifier,

        String studentName,

        String academicProfile,

        String academicYearIdentifier,

        String academicYearCode,

        String feeStructureIdentifier,

        String feeStructureName,

        String feeComponentIdentifier,

        String feeComponentName,

        BigDecimal originalFee,

        String obligationIdentifier,

        String obligationLineIdentifier,

        String discountIdentifier,

        BigDecimal discountAmount,

        String approvalBy,

        String approvalReference,

        String discountReason,

        String paymentIdentifier,

        BigDecimal paymentAmount,

        String paymentMethod,

        String paymentReference,

        String paymentAllocationReason,

        String receiptIdentifier,

        String receiptNumber,

        String receiptCorrectionReason

) {
}