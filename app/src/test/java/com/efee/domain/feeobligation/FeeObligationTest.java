/*
 * Reference Implementation:
 * Sprint-001 / Story-005
 * Synchronized: Sprint-003 / Story-010
 * Extended: Sprint-003 / Story-011 
 * Extended: Sprint-003 / Story-012 
 */

package com.efee.domain.feeobligation;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FeeObligationTest {

    @Test
    void shouldCreateFeeObligation() {

        FeeObligation feeObligation =
                new FeeObligation(
                        "FO-001",
                        "ST-001",
                        "AY-2026",
                        "FS-001",
                        List.of(
                                new ObligationLine(
                                        "OL-001",
                                        "FC-TUITION",
                                        BigDecimal.valueOf(5000))));

        assertEquals(
                "FO-001",
                feeObligation.getFeeObligationIdentifier());

        assertEquals(
                "ST-001",
                feeObligation.getStudentIdentifier());

        assertEquals(
                "AY-2026",
                feeObligation.getAcademicYearIdentifier());

        assertEquals(
                "FS-001",
                feeObligation.getFeeStructureIdentifier());

        assertEquals(
                BigDecimal.valueOf(5000),
                feeObligation.getOutstandingAmount());

        assertEquals(
                1,
                feeObligation.getObligationLines().size());

        assertEquals(
                0,
                feeObligation.getPaymentAllocations().size());

        assertEquals(
                0,
                feeObligation.getAppliedDiscounts().size());

        assertEquals(
                FeeObligationLifecycle.ACTIVE,
                feeObligation.getLifecycleState());
    }

    @Test
    void shouldRejectBlankFeeObligationIdentifier() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new FeeObligation(
                        "",
                        "ST-001",
                        "AY-2026",
                        "FS-001",
                        List.of(
                                new ObligationLine(
                                        "OL-001",
                                        "FC-TUITION",
                                        BigDecimal.ONE))));
    }

    @Test
    void shouldRejectBlankStudentIdentifier() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new FeeObligation(
                        "FO-001",
                        "",
                        "AY-2026",
                        "FS-001",
                        List.of(
                                new ObligationLine(
                                        "OL-001",
                                        "FC-TUITION",
                                        BigDecimal.ONE))));
    }

    @Test
    void shouldRejectBlankAcademicYearIdentifier() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new FeeObligation(
                        "FO-001",
                        "ST-001",
                        "",
                        "FS-001",
                        List.of(
                                new ObligationLine(
                                        "OL-001",
                                        "FC-TUITION",
                                        BigDecimal.ONE))));
    }

    @Test
    void shouldRejectBlankFeeStructureIdentifier() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new FeeObligation(
                        "FO-001",
                        "ST-001",
                        "AY-2026",
                        "",
                        List.of(
                                new ObligationLine(
                                        "OL-001",
                                        "FC-TUITION",
                                        BigDecimal.ONE))));
    }

    @Test
    void shouldRejectEmptyObligationLines() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new FeeObligation(
                        "FO-001",
                        "ST-001",
                        "AY-2026",
                        "FS-001",
                        List.of()));
    }

    @Test
    void shouldRetireFeeObligation() {

        FeeObligation feeObligation =
                new FeeObligation(
                        "FO-001",
                        "ST-001",
                        "AY-2026",
                        "FS-001",
                        List.of(
                                new ObligationLine(
                                        "OL-001",
                                        "FC-TUITION",
                                        BigDecimal.valueOf(5000))));

        feeObligation.retire();

        assertEquals(
                FeeObligationLifecycle.RETIRED,
                feeObligation.getLifecycleState());
    }

    @Test
    void shouldRejectRepeatedRetirement() {

        FeeObligation feeObligation =
                new FeeObligation(
                        "FO-001",
                        "ST-001",
                        "AY-2026",
                        "FS-001",
                        List.of(
                                new ObligationLine(
                                        "OL-001",
                                        "FC-TUITION",
                                        BigDecimal.valueOf(5000))));

        feeObligation.retire();

        assertThrows(
                IllegalStateException.class,
                feeObligation::retire);
    }

    @Test
    void shouldRejectDuplicateObligationLines() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new FeeObligation(
                        "FO-001",
                        "ST-001",
                        "AY-2026",
                        "FS-001",
                        List.of(
                                new ObligationLine(
                                        "OL-001",
                                        "FC-TUITION",
                                        BigDecimal.valueOf(5000)),
                                new ObligationLine(
                                        "OL-001",
                                        "FC-LIBRARY",
                                        BigDecimal.valueOf(750)))));
    }

    @Test
    void shouldExposeImmutableObligationLines() {

        FeeObligation feeObligation =
                new FeeObligation(
                        "FO-001",
                        "ST-001",
                        "AY-2026",
                        "FS-001",
                        List.of(
                                new ObligationLine(
                                        "OL-001",
                                        "FC-TUITION",
                                        BigDecimal.valueOf(5000))));

        assertThrows(
                UnsupportedOperationException.class,
                () -> feeObligation.getObligationLines().add(
                        new ObligationLine(
                                "OL-002",
                                "FC-LIBRARY",
                                BigDecimal.valueOf(750))));
    }

    @Test
    void shouldDefensivelyCopyCollections() {

        List<ObligationLine> lines = new ArrayList<>();

        lines.add(
                new ObligationLine(
                        "OL-001",
                        "FC-TUITION",
                        BigDecimal.valueOf(5000)));

        FeeObligation feeObligation =
                new FeeObligation(
                        "FO-001",
                        "ST-001",
                        "AY-2026",
                        "FS-001",
                        lines);

        lines.add(
                new ObligationLine(
                        "OL-002",
                        "FC-LIBRARY",
                        BigDecimal.valueOf(750)));

        assertEquals(
                1,
                feeObligation.getObligationLines().size());
    }

    @Test
    void shouldPreserveOriginalObligationLines() {

        List<ObligationLine> originalLines =
                new ArrayList<>();

        originalLines.add(
                new ObligationLine(
                        "OL-001",
                        "FC-TUITION",
                        BigDecimal.valueOf(5000)));

        FeeObligation feeObligation =
                new FeeObligation(
                        "FO-001",
                        "ST-001",
                        "AY-2026",
                        "FS-001",
                        originalLines);

        originalLines.clear();

        assertEquals(
                1,
                feeObligation.getObligationLines().size());

        assertEquals(
                "OL-001",
                feeObligation.getObligationLines()
                        .get(0)
                        .getObligationLineIdentifier());

        assertEquals(
                BigDecimal.valueOf(5000),
                feeObligation.getOutstandingAmount());
    }

    @Test
    void shouldImplementIdentityEquality() {

        FeeObligation first =
                new FeeObligation(
                        "FO-001",
                        "ST-001",
                        "AY-2026",
                        "FS-001",
                        List.of(
                                new ObligationLine(
                                        "OL-001",
                                        "FC-TUITION",
                                        BigDecimal.ONE)));

        FeeObligation second =
                new FeeObligation(
                        "FO-001",
                        "ST-999",
                        "AY-9999",
                        "FS-999",
                        List.of(
                                new ObligationLine(
                                        "OL-999",
                                        "FC-OTHER",
                                        BigDecimal.TEN)));

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void shouldNotEqualNull() {

        FeeObligation feeObligation =
                new FeeObligation(
                        "FO-001",
                        "ST-001",
                        "AY-2026",
                        "FS-001",
                        List.of(
                                new ObligationLine(
                                        "OL-001",
                                        "FC-TUITION",
                                        BigDecimal.ONE)));

        assertNotEquals(feeObligation, null);
    }

    @Test
    void shouldEqualSameInstance() {

        FeeObligation feeObligation =
                new FeeObligation(
                        "FO-001",
                        "ST-001",
                        "AY-2026",
                        "FS-001",
                        List.of(
                                new ObligationLine(
                                        "OL-001",
                                        "FC-TUITION",
                                        BigDecimal.ONE)));

        assertEquals(feeObligation, feeObligation);
    }

    @Test
    void shouldGenerateReadableToString() {

        FeeObligation feeObligation =
                new FeeObligation(
                        "FO-001",
                        "ST-001",
                        "AY-2026",
                        "FS-001",
                        List.of(
                                new ObligationLine(
                                        "OL-001",
                                        "FC-TUITION",
                                        BigDecimal.valueOf(5000))));

        String value = feeObligation.toString();

        assertTrue(value.contains("FO-001"));
        assertTrue(value.contains("ST-001"));
        assertTrue(value.contains("5000"));
        assertTrue(value.contains("ACTIVE"));
    }

    @Test
    void shouldAllocatePaymentSuccessfully() {

        FeeObligation feeObligation =
                new FeeObligation(
                        "FO-001",
                        "ST-001",
                        "AY-2026",
                        "FS-001",
                        List.of(
                                new ObligationLine(
                                        "OL-001",
                                        "FC-TUITION",
                                        BigDecimal.valueOf(5000))));

        PaymentAllocation paymentAllocation =
                new PaymentAllocation(
                        "PAY-100",
                        "OL-001",
                        BigDecimal.valueOf(1500),
                        Instant.now(),
                        "Tuition Payment");

        feeObligation.allocatePayment(paymentAllocation);

        assertEquals(
                BigDecimal.valueOf(3500),
                feeObligation.getOutstandingAmount());

        assertEquals(
                FeeObligationLifecycle.ACTIVE,
                feeObligation.getLifecycleState());

        assertEquals(
                1,
                feeObligation.getPaymentAllocations().size());

        assertEquals(
                paymentAllocation,
                feeObligation.getPaymentAllocations().get(0));
    }

    @Test
    void shouldAccumulateMultiplePaymentAllocations() {

        FeeObligation feeObligation =
                new FeeObligation(
                        "FO-001",
                        "ST-001",
                        "AY-2026",
                        "FS-001",
                        List.of(
                                new ObligationLine(
                                        "OL-001",
                                        "FC-TUITION",
                                        BigDecimal.valueOf(5000))));

        feeObligation.allocatePayment(
                new PaymentAllocation(
                        "PAY-100",
                        "OL-001",
                        BigDecimal.valueOf(1500),
                        Instant.now(),
                        "First Alloc"));

        feeObligation.allocatePayment(
                new PaymentAllocation(
                        "PAY-101",
                        "OL-001",
                        BigDecimal.valueOf(2000),
                        Instant.now(),
                        "Second Alloc"));

        assertEquals(
                BigDecimal.valueOf(1500),
                feeObligation.getOutstandingAmount());

        assertEquals(
                2,
                feeObligation.getPaymentAllocations().size());
    }

    @Test
    void shouldReduceOutstandingAmountToZero() {

        FeeObligation feeObligation =
                new FeeObligation(
                        "FO-001",
                        "ST-001",
                        "AY-2026",
                        "FS-001",
                        List.of(
                                new ObligationLine(
                                        "OL-001",
                                        "FC-TUITION",
                                        BigDecimal.valueOf(5000))));

        feeObligation.allocatePayment(
                new PaymentAllocation(
                        "PAY-100",
                        "OL-001",
                        BigDecimal.valueOf(5000),
                        Instant.now(),
                        "Full payment"));

        assertEquals(
                BigDecimal.ZERO,
                feeObligation.getOutstandingAmount());
    }

    @Test
    void shouldRejectAllocationExceedingLineAmount() {

        FeeObligation feeObligation =
                new FeeObligation(
                        "FO-001",
                        "ST-001",
                        "AY-2026",
                        "FS-001",
                        List.of(
                                new ObligationLine(
                                        "OL-001",
                                        "FC-TUITION",
                                        BigDecimal.valueOf(5000))));

        assertThrows(
                IllegalArgumentException.class,
                () -> feeObligation.allocatePayment(
                        new PaymentAllocation(
                                "PAY-100",
                                "OL-001",
                                BigDecimal.valueOf(5001),
                                Instant.now(),
                                "Over allocation")));
    }

    @Test
    void shouldRejectDuplicatePaymentAllocation() {

        FeeObligation feeObligation =
                new FeeObligation(
                        "FO-001",
                        "ST-001",
                        "AY-2026",
                        "FS-001",
                        List.of(
                                new ObligationLine(
                                        "OL-001",
                                        "FC-TUITION",
                                        BigDecimal.valueOf(5000))));

        PaymentAllocation paymentAllocation =
                new PaymentAllocation(
                        "PAY-100",
                        "OL-001",
                        BigDecimal.valueOf(1000),
                        Instant.now(),
                        "Tuition Payment");

        feeObligation.allocatePayment(paymentAllocation);

        assertThrows(
                IllegalArgumentException.class,
                () -> feeObligation.allocatePayment(paymentAllocation));
    }

    @Test
    void shouldRejectAllocationToNonExistentObligationLine() {

        FeeObligation feeObligation =
                new FeeObligation(
                        "FO-001",
                        "ST-001",
                        "AY-2026",
                        "FS-001",
                        List.of(
                                new ObligationLine(
                                        "OL-001",
                                        "FC-TUITION",
                                        BigDecimal.valueOf(5000))));

        assertThrows(
                IllegalArgumentException.class,
                () -> feeObligation.allocatePayment(
                        new PaymentAllocation(
                                "PAY-100",
                                "OL-999",
                                BigDecimal.valueOf(1000),
                                Instant.now(),
                                "Non existent")));
    }

    @Test
    void shouldRejectPaymentAllocationWhenRetired() {

        FeeObligation feeObligation =
                new FeeObligation(
                        "FO-001",
                        "ST-001",
                        "AY-2026",
                        "FS-001",
                        List.of(
                                new ObligationLine(
                                        "OL-001",
                                        "FC-TUITION",
                                        BigDecimal.valueOf(5000))));

        feeObligation.retire();

        assertThrows(
                IllegalStateException.class,
                () -> feeObligation.allocatePayment(
                        new PaymentAllocation(
                                "PAY-100",
                                "OL-001",
                                BigDecimal.valueOf(1000),
                                Instant.now(),
                                "Alloc on retired")));
    }

    @Test
    void shouldRejectNullPaymentAllocation() {

        FeeObligation feeObligation =
                new FeeObligation(
                        "FO-001",
                        "ST-001",
                        "AY-2026",
                        "FS-001",
                        List.of(
                                new ObligationLine(
                                        "OL-001",
                                        "FC-TUITION",
                                        BigDecimal.valueOf(5000))));

        assertThrows(
                IllegalArgumentException.class,
                () -> feeObligation.allocatePayment(null));
    }

    @Test
    void shouldExposeImmutablePaymentAllocations() {

        FeeObligation feeObligation =
                new FeeObligation(
                        "FO-001",
                        "ST-001",
                        "AY-2026",
                        "FS-001",
                        List.of(
                                new ObligationLine(
                                        "OL-001",
                                        "FC-TUITION",
                                        BigDecimal.valueOf(5000))));

        feeObligation.allocatePayment(
                new PaymentAllocation(
                        "PAY-100",
                        "OL-001",
                        BigDecimal.valueOf(1000),
                        Instant.now(),
                        "Alloc"));

        assertThrows(
                UnsupportedOperationException.class,
                () -> feeObligation.getPaymentAllocations().add(
                        new PaymentAllocation(
                                "PAY-101",
                                "OL-001",
                                BigDecimal.valueOf(500),
                                Instant.now(),
                                "Direct modification")));
    }

    @Test
    void shouldApplyDiscountSuccessfully() {

        FeeObligation feeObligation =
                new FeeObligation(
                        "FO-001",
                        "ST-001",
                        "AY-2026",
                        "FS-001",
                        List.of(
                                new ObligationLine(
                                        "OL-001",
                                        "FC-TUITION",
                                        BigDecimal.valueOf(5000))));

        AppliedDiscount discount =
                new AppliedDiscount(
                        "DISC-100",
                        "OL-001",
                        BigDecimal.valueOf(1500),
                        Instant.now(),
                        "Merit Concession");

        feeObligation.applyDiscount(discount);

        assertEquals(
                BigDecimal.valueOf(3500),
                feeObligation.getOutstandingAmount());

        assertEquals(
                FeeObligationLifecycle.ACTIVE,
                feeObligation.getLifecycleState());

        assertEquals(
                1,
                feeObligation.getAppliedDiscounts().size());

        assertEquals(
                discount,
                feeObligation.getAppliedDiscounts().get(0));
    }

    @Test
    void shouldAccumulateMultipleAppliedDiscounts() {

        FeeObligation feeObligation =
                new FeeObligation(
                        "FO-001",
                        "ST-001",
                        "AY-2026",
                        "FS-001",
                        List.of(
                                new ObligationLine(
                                        "OL-001",
                                        "FC-TUITION",
                                        BigDecimal.valueOf(5000))));

        feeObligation.applyDiscount(
                new AppliedDiscount(
                        "DISC-100",
                        "OL-001",
                        BigDecimal.valueOf(1500),
                        Instant.now(),
                        "First Concession"));

        feeObligation.applyDiscount(
                new AppliedDiscount(
                        "DISC-101",
                        "OL-001",
                        BigDecimal.valueOf(2000),
                        Instant.now(),
                        "Second Concession"));

        assertEquals(
                BigDecimal.valueOf(1500),
                feeObligation.getOutstandingAmount());

        assertEquals(
                2,
                feeObligation.getAppliedDiscounts().size());
    }

    @Test
    void shouldReduceOutstandingAmountToZeroViaDiscount() {

        FeeObligation feeObligation =
                new FeeObligation(
                        "FO-001",
                        "ST-001",
                        "AY-2026",
                        "FS-001",
                        List.of(
                                new ObligationLine(
                                        "OL-001",
                                        "FC-TUITION",
                                        BigDecimal.valueOf(5000))));

        feeObligation.applyDiscount(
                new AppliedDiscount(
                        "DISC-100",
                        "OL-001",
                        BigDecimal.valueOf(5000),
                        Instant.now(),
                        "100% Scholarship"));

        assertEquals(
                BigDecimal.ZERO,
                feeObligation.getOutstandingAmount());
    }

    @Test
    void shouldRejectDiscountExceedingLineAmount() {

        FeeObligation feeObligation =
                new FeeObligation(
                        "FO-001",
                        "ST-001",
                        "AY-2026",
                        "FS-001",
                        List.of(
                                new ObligationLine(
                                        "OL-001",
                                        "FC-TUITION",
                                        BigDecimal.valueOf(5000))));

        assertThrows(
                IllegalArgumentException.class,
                () -> feeObligation.applyDiscount(
                        new AppliedDiscount(
                                "DISC-100",
                                "OL-001",
                                BigDecimal.valueOf(5001),
                                Instant.now(),
                                "Over allocation")));
    }

    @Test
    void shouldRejectDuplicateAppliedDiscount() {

        FeeObligation feeObligation =
                new FeeObligation(
                        "FO-001",
                        "ST-001",
                        "AY-2026",
                        "FS-001",
                        List.of(
                                new ObligationLine(
                                        "OL-001",
                                        "FC-TUITION",
                                        BigDecimal.valueOf(5000))));

        AppliedDiscount discount =
                new AppliedDiscount(
                        "DISC-100",
                        "OL-001",
                        BigDecimal.valueOf(1000),
                        Instant.now(),
                        "Scholarship");

        feeObligation.applyDiscount(discount);

        assertThrows(
                IllegalArgumentException.class,
                () -> feeObligation.applyDiscount(discount));
    }

    @Test
    void shouldRejectDiscountToNonExistentObligationLine() {

        FeeObligation feeObligation =
                new FeeObligation(
                        "FO-001",
                        "ST-001",
                        "AY-2026",
                        "FS-001",
                        List.of(
                                new ObligationLine(
                                        "OL-001",
                                        "FC-TUITION",
                                        BigDecimal.valueOf(5000))));

        assertThrows(
                IllegalArgumentException.class,
                () -> feeObligation.applyDiscount(
                        new AppliedDiscount(
                                "DISC-100",
                                "OL-999",
                                BigDecimal.valueOf(1000),
                                Instant.now(),
                                "Non existent")));
    }

    @Test
    void shouldRejectDiscountApplicationWhenRetired() {

        FeeObligation feeObligation =
                new FeeObligation(
                        "FO-001",
                        "ST-001",
                        "AY-2026",
                        "FS-001",
                        List.of(
                                new ObligationLine(
                                        "OL-001",
                                        "FC-TUITION",
                                        BigDecimal.valueOf(5000))));

        feeObligation.retire();

        assertThrows(
                IllegalStateException.class,
                () -> feeObligation.applyDiscount(
                        new AppliedDiscount(
                                "DISC-100",
                                "OL-001",
                                BigDecimal.valueOf(1000),
                                Instant.now(),
                                "Concession on retired")));
    }

    @Test
    void shouldRejectNullAppliedDiscount() {

        FeeObligation feeObligation =
                new FeeObligation(
                        "FO-001",
                        "ST-001",
                        "AY-2026",
                        "FS-001",
                        List.of(
                                new ObligationLine(
                                        "OL-001",
                                        "FC-TUITION",
                                        BigDecimal.valueOf(5000))));

        assertThrows(
                IllegalArgumentException.class,
                () -> feeObligation.applyDiscount(null));
    }

    @Test
    void shouldExposeImmutableAppliedDiscounts() {

        FeeObligation feeObligation =
                new FeeObligation(
                        "FO-001",
                        "ST-001",
                        "AY-2026",
                        "FS-001",
                        List.of(
                                new ObligationLine(
                                        "OL-001",
                                        "FC-TUITION",
                                        BigDecimal.valueOf(5000))));

        feeObligation.applyDiscount(
                new AppliedDiscount(
                        "DISC-100",
                        "OL-001",
                        BigDecimal.valueOf(1000),
                        Instant.now(),
                        "Alloc"));

        assertThrows(
                UnsupportedOperationException.class,
                () -> feeObligation.getAppliedDiscounts().add(
                        new AppliedDiscount(
                                "DISC-101",
                                "OL-001",
                                BigDecimal.valueOf(500),
                                Instant.now(),
                                "Direct modification")));
    }

    @Test
    void shouldCoexistPaymentAllocationsAndAppliedDiscounts() {

        FeeObligation feeObligation =
                new FeeObligation(
                        "FO-001",
                        "ST-001",
                        "AY-2026",
                        "FS-001",
                        List.of(
                                new ObligationLine(
                                        "OL-001",
                                        "FC-TUITION",
                                        BigDecimal.valueOf(5000))));

        feeObligation.applyDiscount(
                new AppliedDiscount(
                        "DISC-100",
                        "OL-001",
                        BigDecimal.valueOf(1500),
                        Instant.now(),
                        "Scholarship"));

        feeObligation.allocatePayment(
                new PaymentAllocation(
                        "PAY-100",
                        "OL-001",
                        BigDecimal.valueOf(2000),
                        Instant.now(),
                        "Payment"));

        assertEquals(
                BigDecimal.valueOf(1500),
                feeObligation.getOutstandingAmount());

        assertEquals(1, feeObligation.getAppliedDiscounts().size());
        assertEquals(1, feeObligation.getPaymentAllocations().size());
    }

    @Test
    void shouldAllowDiscountAfterPaymentAllocation() {

        FeeObligation feeObligation =
                new FeeObligation(
                        "FO-001",
                        "ST-001",
                        "AY-2026",
                        "FS-001",
                        List.of(
                                new ObligationLine(
                                        "OL-001",
                                        "FC-TUITION",
                                        BigDecimal.valueOf(5000))));

        feeObligation.allocatePayment(
                new PaymentAllocation(
                        "PAY-100",
                        "OL-001",
                        BigDecimal.valueOf(2000),
                        Instant.now(),
                        "Payment"));

        feeObligation.applyDiscount(
                new AppliedDiscount(
                        "DISC-100",
                        "OL-001",
                        BigDecimal.valueOf(1000),
                        Instant.now(),
                        "Scholarship"));

        assertEquals(
                BigDecimal.valueOf(2000),
                feeObligation.getOutstandingAmount());

        assertEquals(
                1,
                feeObligation.getPaymentAllocations().size());

        assertEquals(
                1,
                feeObligation.getAppliedDiscounts().size());
    }

    @Test
    void shouldRejectAllocationExceedingRemainingOutstandingAfterDiscount() {

        FeeObligation feeObligation =
                new FeeObligation(
                        "FO-001",
                        "ST-001",
                        "AY-2026",
                        "FS-001",
                        List.of(
                                new ObligationLine(
                                        "OL-001",
                                        "FC-TUITION",
                                        BigDecimal.valueOf(5000))));

        feeObligation.applyDiscount(
                new AppliedDiscount(
                        "DISC-100",
                        "OL-001",
                        BigDecimal.valueOf(4000),
                        Instant.now(),
                        "Scholarship"));

        assertThrows(
                IllegalArgumentException.class,
                () -> feeObligation.allocatePayment(
                        new PaymentAllocation(
                                "PAY-100",
                                "OL-001",
                                BigDecimal.valueOf(1001),
                                Instant.now(),
                                "Exceeds remaining line amount")));
    }

}