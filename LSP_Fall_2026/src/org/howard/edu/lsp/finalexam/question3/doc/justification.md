# Question 3 — Part C: Justification of Proposed Design

The proposed CRC-card design in `design.md` transforms the monolithic `ReservationProcessor` into a modular, extensible object-oriented architecture while preserving all existing functionality. Each deficiency identified in `evaluation.md` is directly resolved by specific classes and collaborations in the new design.

---

## 1. Restoring Encapsulation and Information Hiding

* **Deficiency Addressed:** The original `ReservationProcessor` exposed all six instance variables (`requesterName`, `requesterEmail`, `facilityName`, `facilityType`, `requesterType`, `hours`) as `public` fields.
* **How the Proposed Design Solves It:** The domain models—**`Requester`**, **`Facility`**, and **`Reservation`**—encapsulate their attributes as `private` fields and expose only controlled read access through getters. Because internal state is hidden, each domain object protects its own data integrity and can evolve its internal representation without breaking collaborating classes.

---

## 2. Enforcing the Single Responsibility Principle (SRP) and High Cohesion

* **Deficiency Addressed:** `ReservationProcessor.processReservation()` acted as a God Method combining pricing, discount calculation, console formatting, file persistence, user notification, and audit logging.
* **How the Proposed Design Solves It:** Each responsibility is isolated into a dedicated, cohesive class with a single reason to change:
  * **`PricingCalculator`** (collaborating with **`FacilityPricing`** and **`DiscountPolicy`**) handles only cost and discount computation.
  * **`ReservationRepository`** (`FileReservationRepository`) handles only persisting reservation records to `reservations.txt`.
  * **`NotificationService`** (`ConsoleNotificationService`) handles only formatting confirmation details and notifying the **`Requester`**.
  * **`AuditLogger`** (`ConsoleAuditLogger`) handles only capturing and recording the `LocalDateTime.now()` processing timestamp.
  * **`ReservationService`** acts solely as a thin workflow coordinator that orchestrates these collaborators in sequence without implementing any low-level logic itself.

---

## 3. Achieving the Open/Closed Principle (OCP) Through Polymorphism

* **Deficiency Addressed:** The original code used hardcoded `if-else` chains on raw `String` values (`facilityType` and `requesterType`), requiring edits to `processReservation()` whenever new facilities or discount categories were added.
* **How the Proposed Design Solves It:** Pricing and discount rules are extracted behind polymorphic interfaces:
  * **`FacilityPricing`** encapsulates hourly rates in separate implementations (`ClassroomPricing`, `ConferenceRoomPricing`, `AuditoriumPricing`). Adding a new facility type (e.g., `LaboratoryPricing`) requires adding a new class rather than modifying **`PricingCalculator`** or **`ReservationService`**.
  * **`DiscountPolicy`** encapsulates discount multipliers in separate implementations (`StudentDiscountPolicy`, `FacultyDiscountPolicy`, `StandardNoDiscountPolicy`). Adding a new requester tier (e.g., `AlumniDiscountPolicy`) requires only a new implementation of **`DiscountPolicy`**, leaving existing policies untouched.

---

## 4. Eliminating Tight Coupling via the Dependency Inversion Principle (DIP)

* **Deficiency Addressed:** `ReservationProcessor` was tightly coupled to concrete infrastructure (`new FileWriter("reservations.txt", true)` and `System.out.println(...)`), making it impossible to swap storage or notification mechanisms or test business logic in isolation.
* **How the Proposed Design Solves It:** **`ReservationService`** depends exclusively on abstractions—**`ReservationRepository`**, **`NotificationService`**, and **`AuditLogger`**—rather than concrete I/O classes.
  * Howard University can replace `FileReservationRepository` with a database-backed repository, swap `ConsoleNotificationService` for an SMTP email service, or route `AuditLogger` to a centralized logging framework without changing **`ReservationService`** or **`PricingCalculator`**.
  * Unit tests can inject mock or in-memory implementations of **`ReservationRepository`**, **`NotificationService`**, and **`AuditLogger`** to verify pricing and workflow behavior without touching the file system or standard output.

---

## 5. Improving Domain Modeling and Separation of Concerns

* **Deficiency Addressed:** Distinct real-world concepts (requester, facility, reservation) were flattened into loose primitive fields inside a single procedural class.
* **How the Proposed Design Solves It:** The design explicitly models the problem domain through **`Requester`**, **`Facility`**, and **`Reservation`**. **`Reservation`** composes **`Requester`** and **`Facility`**, cleanly separating domain data from business rules (**`PricingCalculator`**, **`FacilityPricing`**, **`DiscountPolicy`**) and infrastructure (**`ReservationRepository`**, **`NotificationService`**, **`AuditLogger`**). This mirrors the real-world university reservation domain and makes the system significantly easier to understand, maintain, and scale.