package model;

public class Concert extends Event {
    private String artist;
    private double stageFee;

    public Concert(String eventCode, String title, double basePrice, String artist, double stageFee) {
        super(eventCode, title, basePrice);
        setArtist(artist);
        setStageFee(stageFee);
    }

    @Override
    public double calculateTicketPrice() {
        return getBasePrice() + stageFee;
    }

    public String getArtist() { return artist; }
    public double getStageFee() { return stageFee; }

    public void setArtist(String artist) {
        if (artist == null || artist.isEmpty()) {
            throw new IllegalArgumentException("artist must not be empty");
        }
        this.artist = artist;
    }
    public void setStageFee(double stageFee) {
        if (stageFee < 0) {
            throw new IllegalArgumentException("stageFee must not be negative");
        }
        this.stageFee = stageFee;
    }
}
