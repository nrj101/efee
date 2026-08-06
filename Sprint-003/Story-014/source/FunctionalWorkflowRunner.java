package com.efee.application.demo;

import com.efee.application.payment.PaymentService;
import com.efee.domain.academicyear.AcademicYear;
import com.efee.domain.discount.ApprovalInformation;
import com.efee.domain.discount.BusinessJustification;
import com.efee.domain.discount.Discount;
import com.efee.domain.feeobligation.AppliedDiscount;
import com.efee.domain.feeobligation.FeeObligation;
import com.efee.domain.feeobligation.ObligationLine;
import com.efee.domain.feeobligation.PaymentAllocation;
import com.efee.domain.feestructure.FeeComponent;
import com.efee.domain.feestructure.FeeStructure;
import com.efee.domain.payment.Payment;
import com.efee.domain.receipt.Receipt;
import com.efee.domain.student.Student;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

/**
 * Executes the Functional MVP workflow using the supplied scenario.
 *
 * <p>
 * This class is responsible only for orchestration. Business rules
 * remain inside the participating Aggregates and Application Services.
 */
public final class FunctionalWorkflowRunner {

    public DemoResult execute(DemoScenario scenario) {

        Student student =
                new Student(
                        scenario.studentIdentifier(),
                        scenario.studentName(),
                        scenario.academicProfile());

        AcademicYear academicYear =
                new AcademicYear(
                        scenario.academicYearIdentifier(),
                        scenario.academicYearCode(),
                        LocalDate.of(2026, 6, 1),
                        LocalDate.of(2027, 5, 31),
                        scenario.feeStructureIdentifier());

        academicYear.activate();

        FeeComponent feeComponent =
                new FeeComponent(
                        scenario.feeComponentIdentifier(),
                        scenario.feeComponentName(),
                        scenario.originalFee());

        FeeStructure feeStructure =
                new FeeStructure(
                        scenario.feeStructureIdentifier(),
                        scenario.feeStructureName(),
                        List.of(feeComponent));

        ObligationLine obligationLine =
                new ObligationLine(
                        scenario.obligationLineIdentifier(),
                        feeComponent.getFeeComponentIdentifier(),
                        feeComponent.getFeeAmount());

        FeeObligation feeObligation =
                new FeeObligation(
                        scenario.obligationIdentifier(),
                        student.getStudentIdentifier(),
                        academicYear.getAcademicYearIdentifier(),
                        feeStructure.getFeeStructureIdentifier(),
                        List.of(obligationLine));

        ApprovalInformation approvalInformation =
                new ApprovalInformation(
                        scenario.approvalBy(),
                        scenario.approvalReference());

        BusinessJustification businessJustification =
                new BusinessJustification(
                        scenario.discountReason());

        Discount discount =
                new Discount(
                        scenario.discountIdentifier(),
                        student.getStudentIdentifier(),
                        scenario.discountAmount(),
                        approvalInformation,
                        businessJustification);

        AppliedDiscount appliedDiscount =
                new AppliedDiscount(
                        discount.getDiscountIdentifier(),
                        obligationLine.getObligationLineIdentifier(),
                        discount.getDiscountValue(),
                        Instant.now(),
                        scenario.discountReason());

        feeObligation.applyDiscount(appliedDiscount);

        PaymentService paymentService = new PaymentService();

        Payment payment =
                paymentService.recordPayment(
                        scenario.paymentIdentifier(),
                        student.getStudentIdentifier(),
                        scenario.paymentAmount(),
                        scenario.paymentMethod(),
                        scenario.paymentReference());

        payment = paymentService.realisePayment(payment);

        PaymentAllocation paymentAllocation =
                paymentService.allocatePayment(
                        payment,
                        feeObligation,
                        obligationLine.getObligationLineIdentifier(),
                        payment.getPaymentAmount(),
                        Instant.now(),
                        scenario.paymentAllocationReason());

        Receipt receipt =
                new Receipt(
                        scenario.receiptIdentifier(),
                        payment.getPaymentIdentifier(),
                        scenario.receiptNumber(),
                        Instant.now());

        receipt.correct(
                scenario.receiptCorrectionReason());

        return new DemoResult(

                student,

                academicYear,

                feeStructure,

                feeComponent,

                feeObligation,

                discount,

                payment,

                paymentAllocation,

                receipt

        );
    }

}