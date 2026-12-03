package zad1;

public class CardPayment extends Payment {

    public CardPayment(double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("Плащане с карта");
        showAmount();
        System.out.println(" лв.");
    }
}