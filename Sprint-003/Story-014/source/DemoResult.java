package com.efee.application.demo;

import com.efee.domain.academicyear.AcademicYear;
import com.efee.domain.discount.Discount;
import com.efee.domain.feeobligation.FeeObligation;
import com.efee.domain.feeobligation.PaymentAllocation;
import com.efee.domain.feestructure.FeeComponent;
import com.efee.domain.feestructure.FeeStructure;
import com.efee.domain.payment.Payment;
import com.efee.domain.receipt.Receipt;
import com.efee.domain.student.Student;

/**
 * Immutable result produced by executing a demonstration scenario.
 *
 * <p>
 * The runner returns this object after completing the workflow so
 * that different presentation layers (console, tests, future UI,
 * etc.) can inspect the completed business state without duplicating
 * orchestration logic.
 */
public record DemoResult(

        Student student,

        AcademicYear academicYear,

        FeeStructure feeStructure,

        FeeComponent feeComponent,

        FeeObligation feeObligation,

        Discount discount,

        Payment payment,

        PaymentAllocation paymentAllocation,

        Receipt receipt

) {
}