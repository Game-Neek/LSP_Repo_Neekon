package org.howard.edu.lsp.finalexam.question1;
 
public class PaymentClient {
    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();
        System.out.println(processor.processPayment("CREDIT", 100.0));
        System.out.println(processor.processPayment("PAYPAL", 50.5));
        System.out.println(processor.processPayment("BANK", 250.0));
    }
}
