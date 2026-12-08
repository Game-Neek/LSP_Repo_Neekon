# Question 3 — Part B: Proposed Improved Design (CRC Cards)

The following CRC cards decompose the monolithic `ReservationProcessor` into cohesive domain models, polymorphic pricing/discount policies, abstracted infrastructure services, and a thin workflow coordinator while preserving all existing functionality.

---

## Domain Models

Class: Requester
Responsibilities:
- Encapsulate requester details (private name, email, and requester category)
- Provide controlled read access to requester information via getters
Collaborators:
- None

---

Class: Facility
Responsibilities:
- Encapsulate facility details (private facility name and facility type)
- Provide controlled read access to facility information via getters
Collaborators:
- None

---

Class: Reservation
Responsibilities:
- Encapsulate reservation details (private requester, facility, duration in hours, and calculated total cost)
- Maintain reservation state and expose controlled read access to reservation attributes
Collaborators:
- Requester
- Facility

---

## Pricing and Discount Abstractions

Class: FacilityPricing (Interface)
Responsibilities:
- Define the contract for determining the hourly rate of a facility
- Concrete implementations (ClassroomPricing, ConferenceRoomPricing, AuditoriumPricing) encapsulate individual hourly rates ($50.0, $100.0, $250.0) without conditional branching
Collaborators:
- Facility

---

Class: DiscountPolicy (Interface)
Responsibilities:
- Define the contract for applying a discount to a base reservation cost
- Concrete implementations (StudentDiscountPolicy, FacultyDiscountPolicy, StandardNoDiscountPolicy) encapsulate individual discount multipliers (50%, 75%, 100%)
Collaborators:
- Requester

---

Class: PricingCalculator
Responsibilities:
- Compute the base reservation cost from the facility's hourly rate and requested hours
- Apply the appropriate discount policy to determine the final reservation total
Collaborators:
- Reservation
- FacilityPricing
- DiscountPolicy

---

## Infrastructure Abstractions and Implementations

Class: ReservationRepository (Interface)
Responsibilities:
- Define the contract for persisting reservation records
- Concrete implementation (FileReservationRepository) formats reservation data as CSV and appends it to `reservations.txt`
Collaborators:
- Reservation

---

Class: NotificationService (Interface)
Responsibilities:
- Define the contract for delivering reservation confirmation details and notices to the requester
- Concrete implementation (ConsoleNotificationService) formats and displays the confirmation summary and sends the confirmation notice to the requester's email
Collaborators:
- Reservation
- Requester

---

Class: AuditLogger (Interface)
Responsibilities:
- Define the contract for recording when a reservation is processed
- Concrete implementation (ConsoleAuditLogger) captures the current timestamp (`LocalDateTime.now()`) and logs the processing event
Collaborators:
- Reservation

---

## Workflow Coordinator

Class: ReservationService
Responsibilities:
- Coordinate the end-to-end reservation workflow in the proper sequence: calculate total cost, persist the reservation, notify the requester, and log the processing timestamp
- Depend only on abstractions (`PricingCalculator`, `ReservationRepository`, `NotificationService`, `AuditLogger`) rather than concrete I/O or pricing implementations
Collaborators:
- Reservation
- PricingCalculator
- ReservationRepository
- NotificationService
- AuditLogger