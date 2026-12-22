package payment;


public class WalletPayment implements Payable, Refundable {
    private double balance;

    public WalletPayment(double balance) {
        this.balance = balance;
    }

    @Override
    public boolean pay(double amount) {
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        System.out.println("[Wallet] Paid " + amount + ", balance " + balance);
        return true;
    }

    @Override
    public void refund(double amount) {
        balance += amount;
        System.out.println("[Wallet] Refunded " + amount + ", balance " + balance);
    }
}
