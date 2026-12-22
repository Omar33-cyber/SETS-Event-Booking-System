package payment;


public class CreditCardPayment implements Payable, Refundable {
    private final String cardNumber;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public boolean pay(double amount) {
        if (cardNumber.length() != 16) {
            return false;
        }
        for (int i = 0; i < cardNumber.length(); i++) {
            if (!Character.isDigit(cardNumber.charAt(i))) {
                return false;
            }
        }
        System.out.println("[Credit Card] Paid " + amount);
        return true;
    }

    @Override
    public void refund(double amount) {
        System.out.println("[Credit Card] Refunded " + amount);
    }
}
