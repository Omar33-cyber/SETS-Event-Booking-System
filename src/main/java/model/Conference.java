package model;

public class Conference extends Event {
    private int days;
    private double mealFeePerDay;

    public Conference(String eventCode, String title, double basePrice, int days, double mealFeePerDay) {
        super(eventCode, title, basePrice);
        setDays(days);
        setMealFeePerDay(mealFeePerDay);
    }

    @Override
    public double calculateTicketPrice() {
        return getBasePrice() + days * mealFeePerDay;
    }

    public int getDays() { return days; }
    public double getMealFeePerDay() { return mealFeePerDay; }

    public void setDays(int days) {
        if (days < 0) {
            throw new IllegalArgumentException("days must not be negative");
        }
        this.days = days;
    }

    public void setMealFeePerDay(double mealFeePerDay) {
        if (mealFeePerDay < 0) {
            throw new IllegalArgumentException("mealFeePerDay must not be negative");
        }
        this.mealFeePerDay = mealFeePerDay;
    }
}
