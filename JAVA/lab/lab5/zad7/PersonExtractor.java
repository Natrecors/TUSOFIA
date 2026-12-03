package lab.lab5.zad7;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PersonExtractor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = Integer.parseInt(scanner.nextLine());
        Pattern pattern = Pattern.compile("@([^|]+)\\|.*?#(\\d+)\\*");
        
        for (int i = 0; i < n; i++) {
            String line = scanner.nextLine();
            Matcher matcher = pattern.matcher(line);
            
            while (matcher.find()) {
                String name = matcher.group(1);
                String age = matcher.group(2);
                System.out.println(name + " is " + age + " years old.");
            }
        }
    }
}