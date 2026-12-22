# SOLID Checklist

- **Inheritance:** `Concert`, `Conference` and `SportsMatch` extend `Event`, so they share the code, title, base price and validation.
- **Encapsulation:** Fields in the event classes and `Booking` are private. Setters and state methods check every change.
- **Abstract class:** `Event` is abstract, so a generic event cannot be created.
- **Polymorphism:** `BookingItem` calls `calculateTicketPrice()` and each event type runs its own version, with no if/else.
- **SRP:** `Booking` keeps booking data, `InMemoryBookingRepository` stores it, and `BookingService` runs the workflow.
- **OCP:** A new discount, payment method or event is a new class that implements `DiscountStrategy` or `Payable`, or extends `Event`.
- **LSP:** Any `Event` subclass works in `EventCatalog` and `BookingItem`, and never returns a negative price.
- **ISP:** `Payable` and `Refundable` are separate, so `CashPayment` is not forced to implement refund.
- **DIP:** `BookingService` depends on interfaces (`BookingRepository`, `RefundPolicy`, `NotificationChannel`, `Payable`, `Refundable`, and `DiscountStrategy`), not on concrete classes.
