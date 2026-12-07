package org.howard.edu.lsp.finalexam.question1;

/**
 * Payment strategy for processing Credit Card payments.
 */
public class CreditCardPayment implements PaymentStrategy {

    /**
     * Processes a Credit Card payment for the specified amount.
     *
     * @param amount the payment amount
     * @return the formatted Credit Card payment message
     */
    @Override
    public String processPayment(double amount) {
        return "Credit Card payment: $" + amount;
    }
}