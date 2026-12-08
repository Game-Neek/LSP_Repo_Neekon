# Question 2 — Design Explanation, Justification, and Requirements Evolution

## Part C — Design Explanation and Justification

### 1. Pattern Identification and Implementation

The refactored implementation uses two creational design patterns: **Factory Method** and **Singleton**.

#### Factory Method Pattern
The Factory Method pattern defines an interface for creating an object in a superclass while allowing subclasses to decide which concrete class to instantiate. Our implementation demonstrates each role of the pattern:

* **Product (`Document`):** An interface declaring the common contract `String generate()`.
* **Concrete Products (`PdfDocument`, `WordDocument`, `TextDocument`):** Separate classes implementing `Document`, each returning its exact original generation message (`"Generating PDF document"`, `"Generating Word document"`, `"Generating Text document"`).
* **Creator (`DocumentGenerator`):** An abstract class that declares the factory method `protected abstract Document createDocument()` and implements `public String generate()`. Inside `generate()`, it calls `createDocument()`, invokes `document.generate()` polymorphically, and records the generation in the registry—with zero `if-else` type checks.
* **Concrete Creators (`PdfDocumentGenerator`, `WordDocumentGenerator`, `TextDocumentGenerator`):** Subclasses of `DocumentGenerator` that each override `createDocument()` to instantiate and return their corresponding concrete `Document`.

#### Singleton Pattern
The Singleton pattern restricts a class to a single instance and provides a global point of access to it. Our `DocumentRegistry` class demonstrates this pattern through:

* **Private constructor (`private DocumentRegistry()`):** Prevents any external class from instantiating additional `DocumentRegistry` objects with `new`.
* **Static single instance (`private static final DocumentRegistry INSTANCE = new DocumentRegistry()`):** Ensures exactly one `DocumentRegistry` exists for the lifetime of the application.
* **Global access method (`public static DocumentRegistry getInstance()`):** Returns the single shared `DocumentRegistry` instance to any caller.

---

### 2. Design Justification

Compared to the original implementation, combining Factory Method and Singleton resolves two major structural flaws:

1. **Eliminates conditional logic and improves extensibility (OCP & SRP):** In the original `DocumentGenerator.generate(String type)`, object creation, generation