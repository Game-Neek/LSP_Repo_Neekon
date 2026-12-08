# Question 3 — Part A: Object-Oriented Design Evaluation

The `ReservationProcessor` class exhibits several fundamental object-oriented design deficiencies that make the application rigid, fragile, and difficult to extend as Howard University expands its facility reservation system.

---

## 1. Violation of Encapsulation and Information Hiding

`ReservationProcessor` exposes all six of its instance variables as `public`:

* `public String requesterName;`
* `public String requesterEmail;`
* `public String facilityName;`
* `public String facilityType;`
* `public String requesterType;`
* `public int hours;`

Exposing raw internal state breaks **encapsulation**. Any external client can directly read or mutate these fields to arbitrary values at any time without going through a controlled interface or constructor. Because the class cannot control how its state is accessed or modified, it cannot enforce invariants or change its internal representation later without breaking client code.

---

## 2. Violation of the Single Responsibility Principle (SRP) and Low Cohesion

`ReservationProcessor` acts as a **God Class**, and `processReservation()` acts as a monolithic procedural method with **low cohesion**. A single class and method are responsible for six unrelated concerns:

1. **Facility pricing:** Determining `hourlyRate` based on `facilityType`.
2. **Discount policy:** Applying percentage discounts to `total` based on `requesterType`.
3. **Presentation / console output:** Printing formatted confirmation details (`"Reservation Confirmation"`, requester, facility, hours, total) via `System.out.println`.
4. **Data persistence:** Formatting a comma-separated record and appending it directly to `"reservations.txt"` using `FileWriter`.
5. **Notification delivery:** Sending a confirmation notice to `requesterEmail`.
6. **Audit / timestamp logging:** Generating and printing a processing timestamp with `LocalDateTime.now()`.

Because all six responsibilities live inside `processReservation()`, the class has multiple independent reasons to change. A change to the file storage format, discount rules, facility rates, or notification mechanism all require modifying the exact same class and method, increasing the risk of unintended side effects.

---

## 3. Violation of the Open/Closed Principle (OCP) and Lack of Polymorphism

`processReservation()` relies on hardcoded `if-else` chains over raw `String` literals to drive business logic:

* `facilityType.equals("CLASSROOM")`, `"CONFERENCE_ROOM"`, and `"AUDITORIUM"` for hourly rates (`50.0`, `100.0`, `250.0`).
* `requesterType.equals("STUDENT")` and `"FACULTY"` for discount multipliers (`0.50`, `0.75`).

This violates the **Open/Closed Principle** (open for extension, closed for modification). Introducing a new facility type (such as a laboratory or gymnasium) or a new requester category (such as alumni or external guests) forces developers to open and modify `processReservation()`. Rather than using **polymorphism** or strategy abstractions to encapsulate varying pricing and discount behaviors, the design centralizes all branching logic in one place.

---

## 4. Tight Coupling and Violation of the Dependency Inversion Principle (DIP)

`ReservationProcessor` is tightly coupled to concrete, low-level infrastructure classes rather than abstractions:

* **File system coupling:** `new FileWriter("reservations.txt", true)` hardcodes both the persistence mechanism (flat-file I/O) and the exact filename directly inside the business workflow.
* **Console I/O coupling:** `System.out.println(...)` hardcodes both receipt formatting and user notification to standard output.

This violates the **Dependency Inversion Principle**, which states that high-level business logic should depend on abstractions, not concrete implementations. Because these dependencies are hardcoded instead of injected behind interfaces, the university cannot swap flat-file storage for a database, replace console messages with an email service, or unit-test pricing and discount calculations without triggering real file I/O and console output.

---

## 5. Poor Domain Modeling and Lack of Separation of Concerns

The design flattens distinct domain concepts into primitive fields inside a single processor class:

* Requester attributes (`requesterName`, `requesterEmail`, `requesterType`) are not grouped into a cohesive domain object.
* Facility attributes (`facilityName`, `facilityType`) are detached from the pricing rules that belong to facilities.
* Reservation data (`hours`, calculated `total`) is not represented as a dedicated entity.

By placing all data and behavior into one procedural class instead of distributing responsibilities across collaborating domain and service objects, the design loses modularity, reusability, and clarity.