package com.efee.application.demo;

/**
 * Identifies the supported demonstration scenarios
 * for the Domain Functional MVP.
 *
 * <p>
 * Each scenario represents a predefined business
 * workflow that can be executed by the
 * FunctionalMvpDemo.
 */
public enum DemoScenarioType {

    /**
     * Standard happy-path demonstration.
     *
     * Original Fee      : ₹5000
     * Discount          : ₹500
     * Payment           : ₹2000
     * Outstanding       : ₹2500
     */
    DEFAULT,

    /**
     * Scenario values supplied interactively
     * by the user through the CLI.
     */
    CUSTOM

}