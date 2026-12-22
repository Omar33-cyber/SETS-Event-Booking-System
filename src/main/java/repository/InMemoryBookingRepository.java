package repository;

import exception.BookingNotFoundException;
import java.util.ArrayList;
import model.Booking;

public class InMemoryBookingRepository implements BookingRepository {
    private final ArrayList<Booking> bookings = new ArrayList<>();

    @Override
    public void save(Booking booking) {
        bookings.add(booking);
    }

    @Override
    public Booking findById(String id) {
        for (Booking booking : bookings) {
            if (booking.getBookingId().equals(id)) {
                return booking;
            }
        }
        throw new BookingNotFoundException("Booking not found: " + id);
    }

    @Override
    public ArrayList<Booking> findAll() {
        return bookings;
    }
}
