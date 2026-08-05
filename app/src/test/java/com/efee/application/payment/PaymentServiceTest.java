package com.efee.application.payment;
/*
 * Reference Implementation:
 * Sprint-002 / Story-008
 * Extended: Sprint-003 / Story-013
 */

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import com.efee.domain.payment.Payment;
import com.efee.domain.payment.PaymentLifecycle;
import com.efee.domain.feeobligation.FeeObligation;
import com.efee.domain.feeobligation.ObligationLine;
import com.efee.domain.feeobligation.PaymentAllocation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PaymentServiceTest {

    private final PaymentService paymentService = new PaymentService();

    @Test
    void shouldRecordPaymentSuccessfully() {

        Payment payment = paymentService.recordPayment(
                "PAY-001",
                "STUDENT-123",
                new BigDecimal("100.00"),
                "CASH",
                "REF-001");

        assertAll(
                () -> assertEquals("PAY-001", payment.getPaymentIdentifier()),
                () -> assertEquals("STUDENT-123", payment.getPayerIdentifier()),
                () -> assertEquals(
                        new BigDecimal("100.00"),
                        payment.getPaymentAmount()),
                () -> assertEquals("CASH", payment.getPaymentMethod()),
                () -> assertEquals("REF-001", payment.getPaymentReference()),
                () -> assertEquals(
                        PaymentLifecycle.RECORDED,
                        payment.getLifecycleState())
        );
    }

    @Test
    void shouldCreatePaymentWithoutReference() {

        Payment payment = paymentService.recordPayment(
                "PAY-002",
                "STUDENT-456",
                new BigDecimal("50.00"),
                "CARD",
                null);

        assertAll(
                () -> assertNull(payment.getPaymentReference()),
                () -> assertEquals(
                        PaymentLifecycle.RECORDED,
                        payment.getLifecycleState())
        );
    }

    @Test
    void shouldRealisePaymentSuccessfully() {

        Payment payment = paymentService.recordPayment(
                "PAY-003",
                "STUDENT-789",
                new BigDecimal("200.00"),
                "BANK_TRANSFER",
                "REF-002");

        Payment realisedPayment =
                paymentService.realisePayment(payment);

        assertAll(
                () -> assertSame(payment, realisedPayment),
                () -> assertEquals(
                        PaymentLifecycle.REALISED,
                        realisedPayment.getLifecycleState())
        );
    }

    @Test
    void shouldRejectRealisingAlreadyRealisedPayment() {

        Payment payment = paymentService.recordPayment(
                "PAY-004",
                "STUDENT-111",
                new BigDecimal("75.00"),
                "CHEQUE",
                null);

        paymentService.realisePayment(payment);

        assertThrows(
                IllegalStateException.class,
                () -> paymentService.realisePayment(payment));
    }

    @Test
    void shouldAllocatePaymentSuccessfully() {

        Payment payment = paymentService.recordPayment(
                "PAY-001",
                "STUDENT-123",
                BigDecimal.valueOf(1000),
                "CASH",
                "REF-001");
        
        paymentService.realisePayment(payment); // Eligible for allocation

        ObligationLine line = new ObligationLine(
                "OL-001",
                "FC-TUITION",
                BigDecimal.valueOf(5000));

        FeeObligation feeObligation = new FeeObligation(
                "FO-001",
                "STUDENT-123",
                "AY-2026",
                "FS-001",
                List.of(line));

        Instant timestamp = Instant.now();
        PaymentAllocation allocation = paymentService.allocatePayment(
                payment,
                feeObligation,
                "OL-001",
                BigDecimal.valueOf(1000),
                timestamp,
                "Tuition Payment");

        assertAll(
                () -> assertNotNull(allocation),
                () -> assertEquals("PAY-001", allocation.getPaymentIdentifier()),
                () -> assertEquals("OL-001", allocation.getObligationLineIdentifier()),
                () -> assertEquals(BigDecimal.valueOf(1000), allocation.getAllocatedAmount()),
                () -> assertEquals(timestamp, allocation.getAllocationTimestamp()),
                () -> assertEquals("Tuition Payment", allocation.getAllocationReason()),
                () -> assertEquals(BigDecimal.valueOf(4000), feeObligation.getOutstandingAmount())
        );
    }

    @Test
    void shouldRejectAllocationWhenPaymentNull() {

        ObligationLine line = new ObligationLine(
                "OL-001",
                "FC-TUITION",
                BigDecimal.valueOf(5000));

        FeeObligation feeObligation = new FeeObligation(
                "FO-001",
                "STUDENT-123",
                "AY-2026",
                "FS-001",
                List.of(line));

        assertThrows(
                IllegalArgumentException.class,
                () -> paymentService.allocatePayment(
                        null,
                        feeObligation,
                        "OL-001",
                        BigDecimal.valueOf(1000),
                        Instant.now(),
                        "Reason"));
    }

    @Test
    void shouldRejectAllocationWhenFeeObligationNull() {

        Payment payment = paymentService.recordPayment(
                "PAY-001",
                "STUDENT-123",
                BigDecimal.valueOf(1000),
                "CASH",
                "REF-001");
        paymentService.realisePayment(payment);

        assertThrows(
                IllegalArgumentException.class,
                () -> paymentService.allocatePayment(
                        payment,
                        null,
                        "OL-001",
                        BigDecimal.valueOf(1000),
                        Instant.now(),
                        "Reason"));
    }

    @Test
    void shouldRejectAllocationWhenPaymentNotRealised() {

        Payment payment = paymentService.recordPayment(
                "PAY-001",
                "STUDENT-123",
                BigDecimal.valueOf(1000),
                "CASH",
                "REF-001"); // Under RECORDED state, not realised

        ObligationLine line = new ObligationLine(
                "OL-001",
                "FC-TUITION",
                BigDecimal.valueOf(5000));

        FeeObligation feeObligation = new FeeObligation(
                "FO-001",
                "STUDENT-123",
                "AY-2026",
                "FS-001",
                List.of(line));

        assertThrows(
                IllegalStateException.class,
                () -> paymentService.allocatePayment(
                        payment,
                        feeObligation,
                        "OL-001",
                        BigDecimal.valueOf(1000),
                        Instant.now(),
                        "Reason"));
    }

    @Test
    void shouldRejectAllocationWhenAggregateRejectsOperation() {

        Payment payment = paymentService.recordPayment(
                "PAY-001",
                "STUDENT-123",
                BigDecimal.valueOf(1000),
                "CASH",
                "REF-001");
        paymentService.realisePayment(payment);

        ObligationLine line = new ObligationLine(
                "OL-001",
                "FC-TUITION",
                BigDecimal.valueOf(5000));

        FeeObligation feeObligation = new FeeObligation(
                "FO-001",
                "STUDENT-123",
                "AY-2026",
                "FS-001",
                List.of(line));

        assertAll(
                // Exceeds line amount (5001 > 5000)
                () -> assertThrows(IllegalArgumentException.class, () -> paymentService.allocatePayment(
                        payment,
                        feeObligation,
                        "OL-001",
                        BigDecimal.valueOf(5001),
                        Instant.now(),
                        "Exceeds line amount")),
                // Non-existent target obligation line
                () -> assertThrows(IllegalArgumentException.class, () -> paymentService.allocatePayment(
                        payment,
                        feeObligation,
                        "OL-INVALID",
                        BigDecimal.valueOf(1000),
                        Instant.now(),
                        "Non-existent line"))
        );
    }
}