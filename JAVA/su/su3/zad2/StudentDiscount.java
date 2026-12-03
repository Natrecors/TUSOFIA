package su3.zad2;

public class StudentDiscount implements DiscountPolicy {
    @Override
    public double calculateDiscount(double price) {
        return price * 0.10;
    }
}