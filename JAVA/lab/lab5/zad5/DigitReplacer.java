package lab.lab5.zad5;
import java.util.Scanner;

public class DigitReplacer {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        System.out.println(input.replaceAll("\\d", "*"));
    }
}