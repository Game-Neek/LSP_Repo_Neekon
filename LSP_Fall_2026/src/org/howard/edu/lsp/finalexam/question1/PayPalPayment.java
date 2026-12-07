package org.howard.edu.lsp.finalexam.question1;

/**
 * Payment strategy for processing PayPal payments.
 */
public class PayPalPayment implements PaymentStrategy {

    /**
     * Processes a PayPal payment for the specified amount.
     *
     * @param amount the payment amount
     * @return the formatted PayPal payment message
     */
    @Override
    public String processPayment(double amount) {
        return "PayPal payment: $" + amount;
    }
}