package org.howard.edu.lsp.finalexam.question1;
 
public class PaymentProcessor {
    public String processPayment(String paymentType, double amount) {
        if (paymentType.equalsIgnoreCase("CREDIT")) {
            return "Credit Card payment: $" + amount;
        } else if (paymentType.equalsIgnoreCase("PAYPAL")) {
            return "PayPal payment: $" + amount;
        } else if (paymentType.equalsIgnoreCase("BANK")) {
            return "Bank Transfer payment: $" + amount;
        } else {
            throw new IllegalArgumentException("Unsupported payment type");
        }
    }
}
