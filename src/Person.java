import java.util.Random;

class Person {
    private PaymentMethod[] paymentMethods;
    private Random random;

    public Person() {
        paymentMethods = new PaymentMethod[]{
                new CashPayment(1000),
                new BankCard(5000, 2000),
                new CreditCard(3000)
        };
        random = new Random();
    }

    public boolean buyItem(double price) {
        int index = random.nextInt(paymentMethods.length);
        return paymentMethods[index].pay(price);
    }

    public void showBalances() {
        System.out.println("Балансы способов оплаты:");
        System.out.println("Наличные: " + paymentMethods[0].getBalance());
        System.out.println("Банковская карта: " + paymentMethods[1].getBalance());
        System.out.println("Кредитная карта (оставшийся лимит): " + ((CreditCard) paymentMethods[2]).getLimit());
    }

}