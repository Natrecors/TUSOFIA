package zad1;

import java.util.Locale;

public abstract class Payment implements Payable {
    protected double amount;

    public Payment(double amount) {
        this.amount = amount;
    }

    public void showAmount() {
        System.out.printf(Locale.US, "Сума: %.2f", amount);
    }

    @Override
    public abstract void pay();
}