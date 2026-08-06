package com.efee.application.demo;

import java.math.BigDecimal;
import java.util.Scanner;

/**
 * Factory responsible for creating demonstration scenarios.
 *
 * <p>
 * The factory centralizes all demo input creation so that the
 * workflow runner remains completely independent of where the
 * scenario data originates.
 */
public final class DemoScenarioFactory {

    private DemoScenarioFactory() {
    }

    /**
     * Creates one of the supported demonstration scenarios.
     */
    public static DemoScenario create(
            DemoScenarioType scenarioType,
            Scanner scanner) {

        return switch (scenarioType) {

            case DEFAULT -> createDefaultScenario();

            case CUSTOM -> createCustomScenario(scanner);

        };
    }

    /**
     * Creates the deterministic default demonstration scenario.
     */
    private static DemoScenario createDefaultScenario() {

        return new DemoScenario(

                "STUD-001",
                "John Doe",
                "Grade 10",

                "AY-2026",
                "AY-2026-2027",

                "FS-001",
                "Grade 10 Standard",

                "COMP-001",
                "Tuition Fee",

                new BigDecimal("5000.00"),

                "OBL-001",
                "LINE-001",

                "DISC-001",
                new BigDecimal("500.00"),

                "Principal",
                "REF-102",
                "Merit Scholarship",

                "PAY-001",
                new BigDecimal("2000.00"),
                "BANK_TRANSFER",
                "TXN-987654",
                "Term 1",

                "REC-001",
                "RCPT-2026-10001",
                "Deposit correlation update"
        );
    }

    /**
     * Creates a demonstration scenario using values entered by the user.
     *
     * <p>
     * Pressing ENTER accepts the default value shown in brackets.
     */
    private static DemoScenario createCustomScenario(Scanner scanner) {

        System.out.println();
        System.out.println("===== Custom Demo Scenario =====");
        System.out.println("Press ENTER to accept the default value.");
        System.out.println();

        String studentIdentifier =
                prompt(scanner, "Student Identifier", "STUD-001");

        String studentName =
                prompt(scanner, "Student Name", "John Doe");

        String academicProfile =
                prompt(scanner, "Academic Profile", "Grade 10");

        String academicYearIdentifier =
                prompt(scanner, "Academic Year Identifier", "AY-2026");

        String academicYearCode =
                prompt(scanner, "Academic Year Code", "AY-2026-2027");

        String feeStructureIdentifier =
                prompt(scanner, "Fee Structure Identifier", "FS-001");

        String feeStructureName =
                prompt(scanner, "Fee Structure Name", "Grade 10 Standard");

        String feeComponentIdentifier =
                prompt(scanner, "Fee Component Identifier", "COMP-001");

        String feeComponentName =
                prompt(scanner, "Fee Component Name", "Tuition Fee");

        BigDecimal originalFee =
                promptDecimal(scanner, "Original Fee", "5000.00");

        String obligationIdentifier =
                prompt(scanner, "Obligation Identifier", "OBL-001");

        String obligationLineIdentifier =
                prompt(scanner, "Obligation Line Identifier", "LINE-001");

        String discountIdentifier =
                prompt(scanner, "Discount Identifier", "DISC-001");

        BigDecimal discountAmount =
                promptDecimal(scanner, "Discount Amount", "500.00");

        String approvalBy =
                prompt(scanner, "Approved By", "Principal");

        String approvalReference =
                prompt(scanner, "Approval Reference", "REF-102");

        String discountReason =
                prompt(scanner, "Discount Reason", "Merit Scholarship");

        String paymentIdentifier =
                prompt(scanner, "Payment Identifier", "PAY-001");

        BigDecimal paymentAmount =
                promptDecimal(scanner, "Payment Amount", "2000.00");

        String paymentMethod =
                prompt(scanner, "Payment Method", "BANK_TRANSFER");

        String paymentReference =
                prompt(scanner, "Payment Reference", "TXN-987654");

        String paymentAllocationReason =
                prompt(scanner, "Allocation Reason", "Term 1");

        String receiptIdentifier =
                prompt(scanner, "Receipt Identifier", "REC-001");

        String receiptNumber =
                prompt(scanner, "Receipt Number", "RCPT-2026-10001");

        String receiptCorrectionReason =
                prompt(scanner, "Receipt Correction Reason",
                        "Deposit correlation update");

        return new DemoScenario(

                studentIdentifier,
                studentName,
                academicProfile,

                academicYearIdentifier,
                academicYearCode,

                feeStructureIdentifier,
                feeStructureName,

                feeComponentIdentifier,
                feeComponentName,

                originalFee,

                obligationIdentifier,
                obligationLineIdentifier,

                discountIdentifier,
                discountAmount,

                approvalBy,
                approvalReference,
                discountReason,

                paymentIdentifier,
                paymentAmount,
                paymentMethod,
                paymentReference,
                paymentAllocationReason,

                receiptIdentifier,
                receiptNumber,
                receiptCorrectionReason
        );
    }

    private static String prompt(
            Scanner scanner,
            String label,
            String defaultValue) {

        System.out.printf("%s [%s]: ", label, defaultValue);

        String value = scanner.nextLine().trim();

        return value.isEmpty() ? defaultValue : value;
    }

    private static BigDecimal promptDecimal(
            Scanner scanner,
            String label,
            String defaultValue) {

        String value = prompt(scanner, label, defaultValue);

        return new BigDecimal(value);
    }

}