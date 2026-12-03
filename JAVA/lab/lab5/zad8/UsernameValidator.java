package lab.lab5.zad8;
import java.util.Scanner;

public class UsernameValidator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        String[] usernames = input.split(",\\s*");
        
        for (String username : usernames) {
            if (username.matches("^[a-zA-Z0-9_-]{3,16}$")) {
                System.out.println(username);
            }
        }
    }
}