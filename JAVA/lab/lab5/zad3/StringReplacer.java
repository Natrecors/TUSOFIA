package lab.lab5.zad3;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringReplacer {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        
        String noSpaces = input.replaceAll("\\s", "_");
        
        Pattern pattern = Pattern.compile("[A-ZА-Я]");
        Matcher matcher = pattern.matcher(noSpaces);
        StringBuilder result = new StringBuilder();
        
        while (matcher.find()) {
            matcher.appendReplacement(result, matcher.group().toLowerCase());
        }
        matcher.appendTail(result);
        
        System.out.println(result.toString());
    }
}