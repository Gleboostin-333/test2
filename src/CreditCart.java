class CreditCard extends PaymentMethod {
    private double limit;

    public CreditCard(double limit) {
        super(0);
        this.limit = limit;
    }

    @Override
    public boolean pay(double amount) {
        if (amount <= limit) {
            limit -= amount;
            return true;
        }
        return false;
    }

    public double getLimit() {
        return limit;
    }
}