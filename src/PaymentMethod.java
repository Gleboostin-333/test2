abstract class PaymentMethod {
    protected double balance;

    protected PaymentMethod(double balance) {
        this.balance = balance;
    }

    protected abstract boolean pay(double amount);

    protected double getBalance() {
        return balance;
    }
}
