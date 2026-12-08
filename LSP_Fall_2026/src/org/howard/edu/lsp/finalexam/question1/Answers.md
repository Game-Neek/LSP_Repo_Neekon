# Question 1 — Design Explanation, Justification, and Requirements Evolution

## Part C — Design Explanation and Justification

### A. Pattern Identification

The refactored implementation uses the **Strategy** design pattern.

The Strategy pattern defines a family of interchangeable algorithms, encapsulates each one in its own class behind a common interface, and allows the active algorithm to be selected and switched at runtime. Our implementation demonstrates each role of the pattern:

* **Strategy (`PaymentStrategy`):** An interface declaring the common contract `String processPayment(double amount)`.
* **Concrete Strategies (`CreditCardPayment`, `PayPalPayment`, `BankTransferPayment`):** Separate classes implementing `PaymentStrategy`, each encapsulating the formatting and processing logic for a single payment method.
* **Context (`PaymentProcessor`):** Holds a reference to the active `PaymentStrategy` (`currentStrategy`) and a lookup map (`Map<String, PaymentStrategy> strategies`). Clients call `setPaymentType(String paymentType)` to switch strategies at runtime on the same `PaymentProcessor` instance, and `processPayment(double amount)` delegates execution directly to `currentStrategy.processPayment(amount)` without any payment-type conditionals.

---

### B. Design Justification

The Strategy pattern is the right choice because the core requirement is to vary payment-processing behavior at runtime while keeping `PaymentProcessor` open for future payment methods.

Compared to the original `if-else` implementation in `PaymentProcessor`, this design provides four concrete improvements:

1. **Eliminates conditional branching in `processPayment()`:** The original `PaymentProcessor.processPayment(String, double)` mixed payment selection with payment execution in a single `if-else if` chain. In the refactored design, `processPayment(double amount)` only verifies that a strategy is selected (throwing `IllegalStateException` otherwise) and delegates to `currentStrategy.processPayment(amount)`.
2. **Single Responsibility Principle (SRP):** Each payment method is isolated in its own class (`CreditCardPayment`, `PayPalPayment`, `BankTransferPayment`). Changes to one payment method's logic cannot accidentally break another.
3. **Open/Closed Principle (OCP):** New payment behaviors can be introduced by adding new `PaymentStrategy` implementations without modifying `PaymentStrategy`, existing strategy classes, or the `processPayment()` method.
4. **Runtime flexibility:** Because `PaymentProcessor` stores `currentStrategy` as an instance field updated by `setPaymentType()`, a client can process a Credit Card payment, switch to PayPal, and switch back to Credit Card using the exact same `PaymentProcessor` instance.

---

## Part D — Requirements Evolution

To support **Apple Pay** and **Google Pay**, only minimal, localized changes are required:

### Classes to Add
1. **`ApplePayPayment.java`:** Create a new class in `org.howard.edu.lsp.finalexam.question1` that implements `PaymentStrategy` and overrides `processPayment(double amount)` to return the Apple Pay payment message (e.g., `"Apple Pay payment: $" + amount`).
2. **`GooglePayPayment.java`:** Create a new class in `org.howard.edu.lsp.finalexam.question1` that implements `PaymentStrategy` and overrides `processPayment(double amount)` to return the Google Pay payment message (e.g., `"Google Pay payment: $" + amount`).

### Methods to Modify
* **`PaymentProcessor()` constructor:** Register the two new strategies in the `strategies` map using their uppercase identifiers, for example:
  * `this.strategies.put("APPLE_PAY", new ApplePayPayment());`
  * `this.strategies.put("GOOGLE_PAY", new GooglePayPayment());`

### Unchanged Components
* **`PaymentStrategy` interface:** No changes required.
* **`CreditCardPayment`, `PayPalPayment`, `BankTransferPayment`:** No changes required.
* **`PaymentProcessor.setPaymentType(String paymentType)`:** No changes required—it automatically resolves the new keys case-insensitively from the `strategies` map.
* **`PaymentProcessor.processPayment(double amount)`:** No changes required—it delegates polymorphically to `currentStrategy.processPayment(amount)`.