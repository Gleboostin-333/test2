public class BankCard extends PaymentMethod{
    private double limit;

    public BankCard(double balance, double limit) {
        super(balance);
        this.limit = limit;
    }

    @Override
    public boolean pay(double amount) {
        if (amount <= balance && amount <= limit) {
            balance -= amount;
            return true;
        }
        return false;
    }
}
