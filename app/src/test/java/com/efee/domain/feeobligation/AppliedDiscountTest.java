/*
 * Reference Implementation:
 * Sprint-003 / Story-012
 */

package com.efee.domain.feeobligation;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

class AppliedDiscountTest {

    @Test
    void shouldCreateAppliedDiscount() {

        Instant timestamp = Instant.now();
        AppliedDiscount discount =
                new AppliedDiscount(
                        "DISC-100",
                        "OL-001",
                        BigDecimal.valueOf(1500),
                        timestamp,
                        "Scholarship Applied");

        assertEquals(
                "DISC-100",
                discount.getDiscountIdentifier());

        assertEquals(
                "OL-001",
                discount.getObligationLineIdentifier());

        assertEquals(
                BigDecimal.valueOf(1500),
                discount.getAppliedAmount());

        assertEquals(
                timestamp,
                discount.getApplicationTimestamp());

        assertEquals(
                "Scholarship Applied",
                discount.getApplicationReason());
    }

    @Test
    void shouldRejectNullDiscountIdentifier() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new AppliedDiscount(
                        null,
                        "OL-001",
                        BigDecimal.ONE,
                        Instant.now(),
                        "Reason"));
    }

    @Test
    void shouldRejectBlankDiscountIdentifier() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new AppliedDiscount(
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
                () -> new AppliedDiscount(
                        "DISC-100",
                        null,
                        BigDecimal.ONE,
                        Instant.now(),
                        "Reason"));
    }

    @Test
    void shouldRejectBlankObligationLineIdentifier() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new AppliedDiscount(
                        "DISC-100",
                        "",
                        BigDecimal.ONE,
                        Instant.now(),
                        "Reason"));
    }

    @Test
    void shouldRejectNullAppliedAmount() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new AppliedDiscount(
                        "DISC-100",
                        "OL-001",
                        null,
                        Instant.now(),
                        "Reason"));
    }

    @Test
    void shouldRejectNegativeAppliedAmount() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new AppliedDiscount(
                        "DISC-100",
                        "OL-001",
                        BigDecimal.valueOf(-50),
                        Instant.now(),
                        "Reason"));
    }

    @Test
    void shouldRejectNullApplicationTimestamp() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new AppliedDiscount(
                        "DISC-100",
                        "OL-001",
                        BigDecimal.ONE,
                        null,
                        "Reason"));
    }

    @Test
    void shouldAllowZeroAppliedAmount() {
        AppliedDiscount discount =
                new AppliedDiscount(
                        "DISC-100",
                        "OL-001",
                        BigDecimal.ZERO,
                        Instant.now(),
                        "Reason");

        assertEquals(
                BigDecimal.ZERO,
                discount.getAppliedAmount());
    }

    @Test
    void shouldImplementValueEquality() {

        Instant timestamp = Instant.now();
        AppliedDiscount first =
                new AppliedDiscount(
                        "DISC-100",
                        "OL-001",
                        BigDecimal.valueOf(1000),
                        timestamp,
                        "Reason");

        AppliedDiscount second =
                new AppliedDiscount(
                        "DISC-100",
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
        AppliedDiscount first =
                new AppliedDiscount(
                        "DISC-100",
                        "OL-001",
                        BigDecimal.valueOf(1000),
                        timestamp,
                        "Reason");

        AppliedDiscount second =
                new AppliedDiscount(
                        "DISC-101",
                        "OL-001",
                        BigDecimal.valueOf(1000),
                        timestamp,
                        "Reason");

        assertNotEquals(first, second);
    }

    @Test
    void shouldNotEqualNull() {

        AppliedDiscount discount =
                new AppliedDiscount(
                        "DISC-100",
                        "OL-001",
                        BigDecimal.valueOf(1000),
                        Instant.now(),
                        "Reason");

        assertNotEquals(discount, null);
    }

    @Test
    void shouldEqualSameInstance() {

        AppliedDiscount discount =
                new AppliedDiscount(
                        "DISC-100",
                        "OL-001",
                        BigDecimal.valueOf(1000),
                        Instant.now(),
                        "Reason");

        assertEquals(discount, discount);
    }

    @Test
    void shouldGenerateReadableToString() {

        AppliedDiscount discount =
                new AppliedDiscount(
                        "DISC-100",
                        "OL-001",
                        BigDecimal.valueOf(1000),
                        Instant.now(),
                        "Reason");

        String value = discount.toString();

        assertTrue(value.contains("DISC-100"));
        assertTrue(value.contains("OL-001"));
        assertTrue(value.contains("1000"));
    }

}