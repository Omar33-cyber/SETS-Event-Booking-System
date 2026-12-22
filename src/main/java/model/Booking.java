package model;

import discount.DiscountStrategy;
import discount.NoDiscount;
import java.util.ArrayList;

public class Booking {
    private final String bookingId;
    private final Customer customer;
    private final ArrayList<BookingItem> items = new ArrayList<>();
    private DiscountStrategy discount = new NoDiscount();
    private boolean paid;
    private boolean cancelled;
    private double amountPaid;

    public Booking(String bookingId, Customer customer) {
        this.bookingId = bookingId;
        this.customer = customer;
    }

    public void addItem(BookingItem item) {
        items.add(item);
    }

    public void setDiscount(DiscountStrategy discount) {
        this.discount = discount;
    }

    public double calculateOriginalTotal() {
        double total = 0;
        for (BookingItem item : items) {
            total += item.getEvent().calculateTicketPrice() * item.getQuantity();
        }
        return total;
    }

    public double calculateTotalAfterDiscount() {
        return discount.apply(calculateOriginalTotal());
    }

    public void ensureNotPaid() {
        if (paid) {
            throw new IllegalStateException("Booking " + bookingId + " is already paid");
        }
    }

    public void ensureCanCancel() {
        if (!paid) {
            throw new IllegalStateException("Booking " + bookingId + " is not paid");
        }
        if (cancelled) {
            throw new IllegalStateException("Booking " + bookingId + " is already cancelled");
        }
    }

    public void markPaid(double amount) {
        ensureNotPaid();
        paid = true;
        amountPaid = amount;
    }

    public void markCancelled() {
        cancelled = true;
    }

    public String getBookingId() { return bookingId; }
    public Customer getCustomer() { return customer; }
    public boolean isPaid() { return paid; }
    public boolean isCancelled() { return cancelled; }
    public double getAmountPaid() { return amountPaid; }
}
