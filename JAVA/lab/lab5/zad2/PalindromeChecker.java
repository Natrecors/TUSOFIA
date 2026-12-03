package lab.lab5.zad2;
import java.util.Scanner;

public class PalindromeChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        String cleanedWord = input.replaceAll("[^a-zA-Zа-яА-Я0-9]", "");
        String reversed = new StringBuilder(cleanedWord).reverse().toString();
        
        if (cleanedWord.equalsIgnoreCase(reversed)) {
            System.out.println("Палиндром е");
        } else {
            System.out.println("Не е палиндром");
        }
    }
}