package com.efee.application.payment;
/*
 * Reference Implementation:
 * Sprint-002 / Story-008
 * Extended: Sprint-003 / Story-013
 */

import java.math.BigDecimal;
import java.time.Instant;
import com.efee.domain.payment.Payment;
import com.efee.domain.payment.PaymentLifecycle;
import com.efee.domain.feeobligation.FeeObligation;
import com.efee.domain.feeobligation.PaymentAllocation;

/**
 * Application Service coordinating the approved Payment Service workflow.
 * Implements only the public operations explicitly authorized by the specification.
 */
public class PaymentService {

    /**
     * Coordinates the approved Record Payment workflow by invoking the
     * approved Payment Aggregate constructor.
     */
    public Payment recordPayment(
            String paymentIdentifier,
            String payerIdentifier,
            BigDecimal paymentAmount,
            String paymentMethod,
            String paymentReference) {

        return new Payment(
                paymentIdentifier,
                payerIdentifier,
                paymentAmount,
                paymentMethod,
                paymentReference);
    }

    /**
     * Coordinates the approved Realise Payment workflow by invoking the
     * approved Payment Aggregate realisation operation.
     */
    public Payment realisePayment(Payment payment) {

        payment.realise();

        return payment;
    }

    /**
     * Coordinates the approved Payment Allocation workflow by validating application-level
     * preconditions and delegating the operation to the FeeObligation Aggregate.
     * 
     * Since repository lookups and persistence infrastructure do not yet exist, this method
     * coordinates the aggregates passed directly as parameters.
     */
    public PaymentAllocation allocatePayment(
            Payment payment,
            FeeObligation feeObligation,
            String obligationLineIdentifier,
            BigDecimal allocatedAmount,
            Instant allocationTimestamp,
            String allocationReason) {

        if (payment == null) {
            throw new IllegalArgumentException("Payment cannot be null.");
        }

        if (feeObligation == null) {
            throw new IllegalArgumentException("Fee Obligation cannot be null.");
        }

        // Verify Payment is eligible for allocation
        if (payment.getLifecycleState() != PaymentLifecycle.REALISED) {
            throw new IllegalStateException(
                    "Payment is not eligible for allocation because its lifecycle state is "
                            + payment.getLifecycleState());
        }

        // Construct the allocation fact and delegate to the FeeObligation aggregate
        PaymentAllocation paymentAllocation = new PaymentAllocation(
                payment.getPaymentIdentifier(),
                obligationLineIdentifier,
                allocatedAmount,
                allocationTimestamp,
                allocationReason);

        feeObligation.allocatePayment(paymentAllocation);

        return paymentAllocation;
    }
}