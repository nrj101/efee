/*
 * Reference Implementation:
 * Sprint-003 / Story-011
 */

package com.efee.domain.feeobligation;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

class PaymentAllocationTest {

    @Test
    void shouldCreatePaymentAllocation() {

        Instant timestamp = Instant.now();
        PaymentAllocation allocation =
                new PaymentAllocation(
                        "PAY-100",
                        "OL-001",
                        BigDecimal.valueOf(1500),
                        timestamp,
                        "Initial Allocation");

        assertEquals(
                "PAY-100",
                allocation.getPaymentIdentifier());

        assertEquals(
                "OL-001",
                allocation.getObligationLineIdentifier());

        assertEquals(
                BigDecimal.valueOf(1500),
                allocation.getAllocatedAmount());

        assertEquals(
                timestamp,
                allocation.getAllocationTimestamp());

        assertEquals(
                "Initial Allocation",
                allocation.getAllocationReason());
    }

    @Test
    void shouldRejectNullPaymentIdentifier() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentAllocation(
                        null,
                        "OL-001",
                        BigDecimal.ONE,
                        Instant.now(),
                        "Reason"));
    }

    @Test
    void shouldRejectBlankPaymentIdentifier() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentAllocation(
                        " ",
                        "OL-001",
                        BigDecimal.ONE,
                        Instant.now(),
                        "Reason"));
    }

    @Test
    void shouldRejectNullObligationLineIdentifier() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentAllocation(
                        "PAY-100",
                        null,
                        BigDecimal.ONE,
                        Instant.now(),
                        "Reason"));
    }

    @Test
    void shouldRejectBlankObligationLineIdentifier() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentAllocation(
                        "PAY-100",
                        "",
                        BigDecimal.ONE,
                        Instant.now(),
                        "Reason"));
    }

    @Test
    void shouldRejectNullAllocatedAmount() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentAllocation(
                        "PAY-100",
                        "OL-001",
                        null,
                        Instant.now(),
                        "Reason"));
    }

    @Test
    void shouldRejectNegativeAllocatedAmount() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentAllocation(
                        "PAY-100",
                        "OL-001",
                        BigDecimal.valueOf(-50),
                        Instant.now(),
                        "Reason"));
    }

    @Test
    void shouldRejectNullAllocationTimestamp() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentAllocation(
                        "PAY-100",
                        "OL-001",
                        BigDecimal.ONE,
                        null,
                        "Reason"));
    }

    @Test
    void shouldAllowZeroAllocatedAmount() {
        PaymentAllocation allocation =
            new PaymentAllocation(
                    "PAY-100",
                    "OL-001",
                    BigDecimal.ZERO,
                    Instant.now(),
                    "Reason");

        assertEquals(
            BigDecimal.ZERO,
            allocation.getAllocatedAmount());
    }

    @Test
    void shouldImplementValueEquality() {

        Instant timestamp = Instant.now();
        PaymentAllocation first =
                new PaymentAllocation(
                        "PAY-100",
                        "OL-001",
                        BigDecimal.valueOf(1000),
                        timestamp,
                        "Reason");

        PaymentAllocation second =
                new PaymentAllocation(
                        "PAY-100",
                        "OL-001",
                        BigDecimal.valueOf(1000),
                        timestamp,
                        "Reason");

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void shouldNotBeEqualWhenValuesDiffer() {

        Instant timestamp = Instant.now();
        PaymentAllocation first =
                new PaymentAllocation(
                        "PAY-100",
                        "OL-001",
                        BigDecimal.valueOf(1000),
                        timestamp,
                        "Reason");

        PaymentAllocation second =
                new PaymentAllocation(
                        "PAY-101",
                        "OL-001",
                        BigDecimal.valueOf(1000),
                        timestamp,
                        "Reason");

        assertNotEquals(first, second);
    }

    @Test
    void shouldNotEqualNull() {

        PaymentAllocation allocation =
                new PaymentAllocation(
                        "PAY-100",
                        "OL-001",
                        BigDecimal.valueOf(1000),
                        Instant.now(),
                        "Reason");

        assertNotEquals(allocation, null);
    }

    @Test
    void shouldEqualSameInstance() {

        PaymentAllocation allocation =
                new PaymentAllocation(
                        "PAY-100",
                        "OL-001",
                        BigDecimal.valueOf(1000),
                        Instant.now(),
                        "Reason");

        assertEquals(allocation, allocation);
    }

    @Test
    void shouldGenerateReadableToString() {

        PaymentAllocation allocation =
                new PaymentAllocation(
                        "PAY-100",
                        "OL-001",
                        BigDecimal.valueOf(1000),
                        Instant.now(),
                        "Reason");

        String value = allocation.toString();

        assertTrue(value.contains("PAY-100"));
        assertTrue(value.contains("OL-001"));
        assertTrue(value.contains("1000"));
    }

}