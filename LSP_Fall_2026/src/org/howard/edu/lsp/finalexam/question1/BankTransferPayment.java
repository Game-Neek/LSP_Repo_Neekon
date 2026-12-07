package org.howard.edu.lsp.finalexam.question1;

/**
 * Payment strategy for processing Bank Transfer payments.
 */
public class BankTransferPayment implements PaymentStrategy {

    /**
     * Processes a Bank Transfer payment for the specified amount.
     *
     * @param amount the payment amount
     * @return the formatted Bank Transfer payment message
     */
    @Override
    public String processPayment(double amount) {
        return "Bank Transfer payment: $" + amount;
    }
}