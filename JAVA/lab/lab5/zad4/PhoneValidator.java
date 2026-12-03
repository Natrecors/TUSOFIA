package lab.lab5.zad4;
import java.util.Scanner;

public class PhoneValidator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String phone = scanner.nextLine();
        
        if (phone.matches("08\\d{8}")) {
            System.out.println("Валиден номер");
        } else {
            System.out.println("Невалиден номер");
        }
    }
}