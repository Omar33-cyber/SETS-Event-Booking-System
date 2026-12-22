package model;

public abstract class Event {
    private final String eventCode;
    private final String title;
    private final double basePrice;

    protected Event(String eventCode, String title, double basePrice) {
        if (title == null || title.isEmpty()) {
            throw new IllegalArgumentException("Title must not be empty");
        }
        if (basePrice < 0) {
            throw new IllegalArgumentException("Price must not be negative");
        }
        this.eventCode = eventCode;
        this.title = title;
        this.basePrice = basePrice;
    }

    public abstract double calculateTicketPrice();

    public String getEventCode() { return eventCode; }
    public String getTitle() { return title; }
    public double getBasePrice() { return basePrice; }
}
