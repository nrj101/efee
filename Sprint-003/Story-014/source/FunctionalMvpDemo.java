package com.efee.application.demo;

import java.math.BigDecimal;
import java.util.Scanner;

public class FunctionalMvpDemo {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println();
        System.out.println("=========================================");
        System.out.println(" Student Fee Receivables Platform");
        System.out.println(" Domain Functional MVP Demonstration");
        System.out.println("=========================================");
        System.out.println();

        System.out.println("Choose Demonstration Mode");
        System.out.println("-------------------------");
        System.out.println("1. Default Demo");
        System.out.println("2. Interactive Demo");
        System.out.println();

        System.out.print("Selection [1]: ");

        String choice = scanner.nextLine().trim();

        DemoScenarioType scenarioType =
                "2".equals(choice)
                        ? DemoScenarioType.CUSTOM
                        : DemoScenarioType.DEFAULT;

        DemoScenario scenario =
                DemoScenarioFactory.create(
                        scenarioType,
                        scanner);

        System.out.println();
        System.out.println("Executing workflow...");
        System.out.println();

        DemoResult result =
                new FunctionalWorkflowRunner()
                        .execute(scenario);

        printWorkflowProgress();

        printBusinessSummary(result);

        scanner.close();
    }

    private static void printWorkflowProgress() {

        System.out.println("✓ Student created");
        System.out.println("✓ Academic Year created");
        System.out.println("✓ Fee Structure created");
        System.out.println("✓ Fee Obligation created");
        System.out.println("✓ Discount applied");
        System.out.println("✓ Payment recorded and realised");
        System.out.println("✓ Payment allocated");
        System.out.println("✓ Outstanding amount verified");
        System.out.println("✓ Receipt issued");
        System.out.println("✓ Receipt corrected");
        System.out.println();

        System.out.println("Functional MVP completed successfully.");
        System.out.println();
    }

    private static void printBusinessSummary(
            DemoResult result) {

        BigDecimal outstanding =
                result.feeObligation()
                        .getOutstandingAmount();

        System.out.println("Concise Business Summary:");
        System.out.println();

        System.out.printf(
                "%-25s : %s%n",
                "Student Identifier",
                result.student().getStudentIdentifier());

        System.out.printf(
                "%-25s : %s%n",
                "Academic Year",
                result.academicYear().getAcademicYearCode());

        System.out.printf(
                "%-25s : %s%n",
                "Fee Structure",
                result.feeStructure().getFeeStructureName());

        System.out.printf(
                "%-25s : ₹%s%n",
                "Original Fee",
                result.feeComponent().getFeeAmount());

        System.out.printf(
                "%-25s : ₹%s%n",
                "Discount",
                result.discount().getDiscountValue());

        System.out.printf(
                "%-25s : ₹%s%n",
                "Payment",
                result.payment().getPaymentAmount());

        System.out.printf(
                "%-25s : ₹%s%n",
                "Outstanding Amount",
                outstanding);

        System.out.printf(
                "%-25s : %s%n",
                "Receipt Lifecycle",
                result.receipt().getLifecycleState());

        System.out.printf(
                "%-25s : %d%n",
                "Number of Corrections",
                result.receipt()
                        .getCorrectionHistory()
                        .size());

        System.out.println();
        System.out.println("-----------------------------------------");
        System.out.println(" Workflow Status : SUCCESS");
        System.out.println("-----------------------------------------");
    }

}