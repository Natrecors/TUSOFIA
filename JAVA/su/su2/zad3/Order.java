package zad3;

import zad1.Payable;

public class Order {
    private Payable payment;

    public Order(Payable payment) {
        this.payment = payment;
    }

    public void checkout() {
        if (payment != null) {
            payment.pay();
        }
    }
}
