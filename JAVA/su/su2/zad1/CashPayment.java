package zad1;

public class CashPayment extends Payment {

    public CashPayment(double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("Плащане в брой");
        showAmount();
        System.out.println(" лв.");
    }
} 
