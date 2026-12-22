package discount;

public class PercentageDiscount implements DiscountStrategy {
    private final double percentage;

    public PercentageDiscount(double percentage) {
        this.percentage = percentage;
    }

    @Override
    public double apply(double originalTotal) {
        return originalTotal - originalTotal * percentage / 100;
    }
}
