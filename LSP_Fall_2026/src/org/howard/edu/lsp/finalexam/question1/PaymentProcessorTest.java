package org.howard.edu.lsp.finalexam.question1;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
 
public class PaymentProcessorTest {
    private PaymentProcessor processor;
    @BeforeEach
    void setUp() {
        processor = new PaymentProcessor();
    }
    /**
     * Verifies that a Credit Card payment of $100.0
     * returns the expected payment message.
     */
    @Test
    void testCreditCardPayment() {
        // TODO: Implement test
    }
    /**
     * Verifies that a PayPal payment of $50.5
     * returns the expected payment message.
     */
    @Test
    void testPayPalPayment() {
        // TODO: Implement test
    }
    /**
     * Verifies that a Bank Transfer payment of $250.0
     * returns the expected payment message.
     */
    @Test
    void testBankTransferPayment() {
        // TODO: Implement test
    }
    /**
     * Verifies that the same PaymentProcessor instance
     * can switch from Credit Card to PayPal and then
     * to Bank Transfer at runtime.
     * Process a payment of $100.0 using each payment
     * type and verify all three results.
     */
    @Test
    void testSwitchingPaymentTypes() {
        // TODO: Implement test
    }

    /**
     * Verifies that a previously selected payment type
     * can be selected again. Using the same instance,
     * process a $200.0 Credit Card payment, switch to PayPal,
     * process another $200.0 payment, then switch back to
     * Credit Card and process a third payment. Verify all three results.
     */
    @Test
    void testSwitchBackToOriginalPaymentType() {
        // TODO: Implement test
    }
    /**
     * Verifies that the original behavior is preserved
     * for zero and negative payment amounts.
     * Process a $0.0 Credit Card payment and a
     * $-10.0 PayPal payment. Verify both results.
     */
    @Test
    void testZeroAndNegativeAmounts() {
        // TODO: Implement test
    }
    /**
     * Verifies that payment type names are case-insensitive.
     * Select "credit" and process a $100.0 payment.
     * Verify the expected Credit Card payment message.
     */
    @Test
    void testCaseInsensitivePaymentType() {
        // TODO: Implement test
    }
    /**
     * Verifies that selecting an unsupported payment
     * type throws IllegalArgumentException with the
     * required exception message.
     */
    @Test
    void testUnsupportedPaymentType() {
        // TODO: Implement test
    }
    /**
     * Verifies that attempting to process a payment
     * before selecting a payment type throws IllegalStateException.
     */
    @Test
    void testPaymentWithoutSelectingType() {
        // TODO: Implement test
    }
}
