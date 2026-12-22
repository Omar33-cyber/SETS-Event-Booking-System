package model;

import java.util.ArrayList;

public class EventCatalog {
    private final ArrayList<Event> events = new ArrayList<>();

    public void addEvent(Event event) {
        events.add(event);
    }

    public Event findByCode(String eventCode) {
        for (Event event : events) {
            if (event.getEventCode().equals(eventCode)) {
                return event;
            }
        }
        return null;
    }
}
