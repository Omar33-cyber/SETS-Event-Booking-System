package discount;

public class FixedAmountDiscount implements DiscountStrategy {
    private final double amount;

    public FixedAmountDiscount(double amount) {
        this.amount = amount;
    }

    @Override
    public double apply(double originalTotal) {
        double total = originalTotal - amount;
        if (total < 0) {
            total = 0;
        }
        return total;
    }
}
