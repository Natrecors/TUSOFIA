package su3.zad2;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        DiscountPolicy[] policies = new DiscountPolicy[6];
        policies[0] = new StudentDiscount();
        policies[1] = new StudentDiscount();
        policies[2] = new WeekendDiscount();
        policies[3] = new WeekendDiscount();
        policies[4] = new NoDiscount();
        policies[5] = new NoDiscount();

        Scanner scanner = new Scanner(System.in);
        System.out.print("Въведете първоначална цена: ");
        
        try {
            double price = scanner.nextDouble();
            double totalDiscount = 0;

            System.out.println("\nНамаления според политиките");
            for (DiscountPolicy policy : policies) {
                double discount = policy.calculateDiscount(price);
                totalDiscount += discount;
                System.out.printf("Политика: %s | Намаление: %.2f лв.%n", policy.getClass().getSimpleName(), discount);
            }
            System.out.printf("%nОбща сума на всички намаления: %.2f лв.%n", totalDiscount);

        } catch (InputMismatchException e) {
            System.out.println("Грешка: Невалиден вход! Трябва да въведете число.");
        }
        scanner.close();
    }
}