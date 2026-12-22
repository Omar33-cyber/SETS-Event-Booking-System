package model;

public class SportsMatch extends Event {
    private String homeTeam;
    private String awayTeam;
    private double stadiumSurcharge;

    public SportsMatch(String eventCode, String title, double basePrice,
                       String homeTeam, String awayTeam, double stadiumSurcharge) {
        super(eventCode, title, basePrice);
        setHomeTeam(homeTeam);
        setAwayTeam(awayTeam);
        setStadiumSurcharge(stadiumSurcharge);
    }

    @Override
    public double calculateTicketPrice() {
        return getBasePrice() + stadiumSurcharge;
    }

    public String getHomeTeam() { return homeTeam; }
    public String getAwayTeam() { return awayTeam; }
    public double getStadiumSurcharge() { return stadiumSurcharge; }

    public void setHomeTeam(String homeTeam) {
        if (homeTeam == null || homeTeam.isEmpty()) {
            throw new IllegalArgumentException("homeTeam must not be empty");
        }
        this.homeTeam = homeTeam;
    }
    public void setAwayTeam(String awayTeam) {
        if (awayTeam == null || awayTeam.isEmpty()) {
            throw new IllegalArgumentException("awayTeam must not be empty");
        }
        this.awayTeam = awayTeam;
    }

    public void setStadiumSurcharge(double stadiumSurcharge) {
        if (stadiumSurcharge < 0) {
            throw new IllegalArgumentException("stadiumSurcharge must not be negative");
        }
        this.stadiumSurcharge = stadiumSurcharge;
    }
}
