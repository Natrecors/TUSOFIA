import zad1.Payable;
import zad2.PaymentFactory;
import zad3.Order;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String type = scanner.nextLine().trim();
        double amount = scanner.nextDouble();

        Payable payment = PaymentFactory.createPayment(type, amount);
        Order order = new Order(payment);
        
        order.checkout();

        scanner.close();
    }
}