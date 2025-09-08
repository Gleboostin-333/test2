public class CashPayment extends PaymentMethod{
    public CashPayment(double balance) {
        super(balance);
    }

    @Override
    public boolean pay(double amount) {
        if (amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }
}
