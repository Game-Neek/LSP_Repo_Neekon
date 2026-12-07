package org.howard.edu.lsp.finalexam.question1;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Context class that delegates payment processing to a selected {@link PaymentStrategy}.
 * Supports switching payment types at runtime without creating a new instance.
 */
public class PaymentProcessor {

    private final Map<String, PaymentStrategy> strategies;
    private PaymentStrategy currentStrategy;

    /**
     * Constructs a {@code PaymentProcessor} initialized with the default
     * supported payment strategies (Credit Card, PayPal, and Bank Transfer).
     */
    public PaymentProcessor() {
        this.strategies = new HashMap<>();
        this.strategies.put("CREDIT", new CreditCardPayment());
        this.strategies.put("PAYPAL", new PayPalPayment());
        this.strategies.put("BANK", new BankTransferPayment());
    }

    /**
     * Selects the active payment strategy based on the given payment type name.
     * Matching is case-insensitive for "CREDIT", "PAYPAL", and "BANK".
     *
     * @param paymentType the payment type identifier
     * @throws IllegalArgumentException if {@code paymentType} is null or unsupported
     */
    public void setPaymentType(String paymentType) {
        if (paymentType == null) {
            throw new IllegalArgumentException("Unsupported payment type");
        }
        PaymentStrategy selected = strategies.get(paymentType.toUpperCase(Locale.ROOT));
        if (selected == null) {
            throw new IllegalArgumentException("Unsupported payment type");
        }
        this.currentStrategy = selected;
    }

    /**
     * Processes a payment using the currently selected {@link PaymentStrategy}.
     *
     * @param amount the payment amount
     * @return the formatted payment confirmation message
     * @throws IllegalStateException if no payment type has been selected
     */
    public String processPayment(double amount) {
        if (currentStrategy == null) {
            throw new IllegalStateException("Payment type must be selected before processing a payment");
        }
        return currentStrategy.processPayment(amount);
    }
}