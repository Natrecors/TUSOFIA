package lab.lab4;
import java.util.InputMismatchException;
import java.util.Scanner;

public class DivisionCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Калкулатор за деление");
        System.out.println("За край въведете -1 като делител.");

        while (true) {
            try {
                System.out.print("Въведете делимо: ");
                int dividend = scanner.nextInt();

                System.out.print("Въведете делител: ");
                int divisor = scanner.nextInt();

                if (divisor == -1) {
                    System.out.println("Край на програмата.");
                    break;
                }

                int result = dividend / divisor;
                System.out.println("Резултат: " + result);

            } catch (ArithmeticException e) {
                System.out.println("Грешка: Опит за деление на 0!");
            } catch (InputMismatchException e) {
                System.out.println("Грешка: Невалиден вход! Трябва да въведете цяло число.");
                scanner.nextLine();
            } finally {
                System.out.println("Опитът за изчисление приключи.");
            }
        }
        
        scanner.close();
    }
}