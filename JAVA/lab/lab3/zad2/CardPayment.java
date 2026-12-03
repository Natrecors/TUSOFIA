package lab.lab3.zad2;

public class CardPayment implements PaymentMethod {
    @Override
    public double calculateFee(double amount) {
        return amount * 0.02;
    }
}
