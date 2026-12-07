package org.howard.edu.lsp.finalexam.question1;

/**
 * Strategy interface for processing tuition payments.
 * Implementations encapsulate specific payment-processing behaviors.
 */
public interface PaymentStrategy {

    /**
     * Processes a payment for the specified amount.
     *
     * @param amount the payment amount
     * @return a formatted message describing the processed payment
     */
    String processPayment(double amount);
}