package lab.lab5.zad1;
import java.util.Scanner;

public class VowelCounter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
       
        String onlyVowels = input.replaceAll("[^aeiouAEIOUаъоуеияюАЪОУЕИЯЮ]", "");
        
        System.out.println(onlyVowels.length());
    }
}