package com.efee.application.demo;

import com.efee.domain.academicyear.AcademicYearLifecycle;
import com.efee.domain.feeobligation.FeeObligationLifecycle;
import com.efee.domain.payment.PaymentLifecycle;
import com.efee.domain.receipt.ReceiptLifecycle;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class FunctionalWorkflowTest {

    @Test
    void shouldExecuteFunctionalMvpWorkflow() {

        // Arrange

        DemoScenario scenario =
                DemoScenarioFactory.create(
                        DemoScenarioType.DEFAULT,
                        null);

        // Act

        DemoResult result =
                new FunctionalWorkflowRunner()
                        .execute(scenario);

        // Assert

        assertAll(

                // Student

                () -> assertTrue(result.student().isActive()),

                // Academic Year

                () -> assertEquals(
                        AcademicYearLifecycle.ACTIVE,
                        result.academicYear().getLifecycleState()),

                // Fee Structure

                () -> assertEquals(
                        "FS-001",
                        result.feeStructure().getFeeStructureIdentifier()),

                () -> assertEquals(
                        1,
                        result.feeStructure()
                                .getFeeComponents()
                                .size()),

                () -> assertTrue(
                        result.feeStructure().isActive()),

                // Fee Obligation

                () -> assertEquals(
                        FeeObligationLifecycle.ACTIVE,
                        result.feeObligation().getLifecycleState()),

                () -> assertEquals(
                        new BigDecimal("2500.00"),
                        result.feeObligation()
                                .getOutstandingAmount()),

                // Discount

                () -> assertEquals(
                        1,
                        result.feeObligation()
                                .getAppliedDiscounts()
                                .size()),

                () -> assertEquals(
                        result.discount().getDiscountIdentifier(),
                        result.feeObligation()
                                .getAppliedDiscounts()
                                .get(0)
                                .getDiscountIdentifier()),

                () -> assertEquals(
                        result.discount().getDiscountValue(),
                        result.feeObligation()
                                .getAppliedDiscounts()
                                .get(0)
                                .getAppliedAmount()),

                // Payment

                () -> assertEquals(
                        PaymentLifecycle.REALISED,
                        result.payment().getLifecycleState()),

                // Allocation

                () -> assertNotNull(
                        result.paymentAllocation()),

                () -> assertEquals(
                        1,
                        result.feeObligation()
                                .getPaymentAllocations()
                                .size()),

                () -> assertEquals(
                        result.payment().getPaymentIdentifier(),
                        result.paymentAllocation()
                                .getPaymentIdentifier()),

                () -> assertEquals(
                        new BigDecimal("2000.00"),
                        result.paymentAllocation()
                                .getAllocatedAmount()),

                () -> assertEquals(
                        result.feeObligation()
                                .getObligationLines()
                                .get(0)
                                .getObligationLineIdentifier(),
                        result.paymentAllocation()
                                .getObligationLineIdentifier()),

                // Receipt

                () -> assertEquals(
                        ReceiptLifecycle.CORRECTED,
                        result.receipt()
                                .getLifecycleState()),

                () -> assertEquals(
                        1,
                        result.receipt()
                                .getCorrectionHistory()
                                .size()),

                () -> assertEquals(
                        "Deposit correlation update",
                        result.receipt()
                                .getCorrectionHistory()
                                .get(0))

        );
    }

}