package su3.zad2;

public class NoDiscount implements DiscountPolicy {
    @Override
    public double calculateDiscount(double price) {
        return 0;
    }
}