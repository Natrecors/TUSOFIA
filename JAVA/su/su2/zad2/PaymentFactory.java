package zad2;

import zad1.CardPayment;
import zad1.CashPayment;
import zad1.Payable;

public class PaymentFactory {
    
    public static Payable createPayment(String type, double amount) {
        if ("card".equalsIgnoreCase(type)) {
            return new CardPayment(amount);
        } else if ("cash".equalsIgnoreCase(type)) {
            return new CashPayment(amount);
        }
        throw new IllegalArgumentException("Невалиден тип плащане: " + type);
    }
}
