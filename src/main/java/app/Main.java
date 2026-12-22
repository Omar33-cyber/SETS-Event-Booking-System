package app;

import discount.PercentageDiscount;
import exception.PaymentFailedException;
import model.Booking;
import model.Concert;
import model.Customer;
import model.Event;
import model.EventCatalog;
import notification.EmailNotification;
import notification.SmsNotification;
import payment.CreditCardPayment;
import payment.Payable;
import payment.Refundable;
import payment.WalletPayment;
import refund.FullRefundPolicy;
import refund.HalfRefundPolicy;
import repository.InMemoryBookingRepository;
import service.BookingService;

public class Main {

    public static void main(String[] args) {
        EventCatalog catalog = new EventCatalog();
        catalog.addEvent(new Concert("CNC-01", "Summer Concert", 400.00, "Amr Diab", 100.00));

        Customer customer = new Customer("Omar", "omar@example.com", "01000000000");
        Event concert = catalog.findByCode("CNC-01");

        System.out.println("\n=== Test 1: Normal booking ===");
        CreditCardPayment card = new CreditCardPayment("1234567812345678");
        BookingService cardService = new BookingService(
                new InMemoryBookingRepository(), new FullRefundPolicy(), new EmailNotification());
        runScenario(cardService, customer, concert, card, card);

        System.out.println("\n=== Test 2: Swap test ===");
        WalletPayment wallet = new WalletPayment(2000.00);
        BookingService walletService = new BookingService(
                new InMemoryBookingRepository(), new HalfRefundPolicy(), new SmsNotification());
        runScenario(walletService, customer, concert, wallet, wallet);

        System.out.println("\n=== Test 3: Failed payment ===");
        BookingService failService = new BookingService(
                new InMemoryBookingRepository(), new FullRefundPolicy(), new EmailNotification());
        Booking booking = failService.createBooking(customer);
        failService.addItem(booking.getBookingId(), concert, 2);
        failService.applyDiscount(booking.getBookingId(), new PercentageDiscount(10));
        try {
            failService.checkout(booking.getBookingId(), new WalletPayment(100.00));
        } catch (PaymentFailedException e) {
            System.out.println("PaymentFailedException: " + e.getMessage());
        }
        System.out.println("Booking paid? " + booking.isPaid());
    }

    private static void runScenario(BookingService service, Customer customer, Event event,
                                    Payable payable, Refundable refundable) {
        Booking booking = service.createBooking(customer);
        String id = booking.getBookingId();
        System.out.println("Created booking " + id);

        service.addItem(id, event, 2);
        System.out.println("Original total: " + booking.calculateOriginalTotal());

        service.applyDiscount(id, new PercentageDiscount(10));
        System.out.println("Total after discount: " + booking.calculateTotalAfterDiscount());

        service.checkout(id, payable);
        System.out.println("Booking paid? " + booking.isPaid());

        service.cancel(id, refundable);
        System.out.println("Booking cancelled? " + booking.isCancelled());

        try {
            service.cancel(id, refundable);
        } catch (IllegalStateException e) {
            System.out.println("IllegalStateException: " + e.getMessage());
        }
    }
}
