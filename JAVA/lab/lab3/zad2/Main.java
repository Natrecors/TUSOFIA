package lab.lab3.zad2;


public class Main {
    public static void main(String[] args) {
        PaymentMethod[] payments = new PaymentMethod[6];
        payments[0] = new CashPayment();
        payments[1] = new CashPayment();
        payments[2] = new CardPayment();
        payments[3] = new CardPayment();
        payments[4] = new BankTransfer();
        payments[5] = new BankTransfer();

        double totalFees = 0;
        double amount = 100.0;

        for (PaymentMethod pm : payments) {
            double fee = pm.calculateFee(amount);
            System.out.printf("Такса за плащане (%s): %.2f лв.%n", pm.getClass().getSimpleName(), fee);
            totalFees += fee;
        }

        System.out.printf("%nОбщ размер на таксите: %.2f лв.%n", totalFees);
    }
}