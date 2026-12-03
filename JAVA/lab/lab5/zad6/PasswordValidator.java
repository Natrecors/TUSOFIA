package lab.lab5.zad6;
import java.util.Scanner;

public class PasswordValidator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String password = scanner.nextLine();
        
        boolean hasMinLength = password.length() >= 8;
        boolean hasLetter = password.matches(".*[a-zA-Zа-яА-Я].*");
        boolean hasDigit = password.matches(".*\\d.*");
        
        if (hasMinLength && hasLetter && hasDigit) {
            System.out.println("Валидна парола");
        } else {
            System.out.println("Невалидна парола");
        }
    }
}