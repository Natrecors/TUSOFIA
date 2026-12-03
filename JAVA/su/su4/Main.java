package su4;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.regex.Pattern;

public class Main {
    private static final Pattern NAME_PATTERN =
            Pattern.compile("^\\p{L}+(\\s+\\p{L}+)+$");

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    private static final Pattern AGE_PATTERN =
            Pattern.compile("^\\d+$");

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Participant> participants = new ArrayList<>();

        System.out.print("Въведете брой записи: ");
        int n = Integer.parseInt(scanner.nextLine().trim());

        for (int i = 1; i <= n; i++) {
            String line = scanner.nextLine();
            String[] parts = line.split(";", -1);

            if (parts.length != 4) {
                System.out.println("Невалиден запис (ред " + i + "): грешен брой полета.");
                continue;
            }

            String name = parts[0].trim();
            String email = parts[1].trim();
            String ageText = parts[2].trim();
            String course = parts[3].trim();

            if (!NAME_PATTERN.matcher(name).matches()) {
                System.out.println("Невалиден запис (ред " + i + "): невалидно име: " + name);
                continue;
            }

            if (!EMAIL_PATTERN.matcher(email).matches()) {
                System.out.println("Невалиден запис (ред " + i + "): невалиден имейл: " + email);
                continue;
            }

            if (!AGE_PATTERN.matcher(ageText).matches()) {
                System.out.println("Невалиден запис (ред " + i + "): възрастта трябва да съдържа само цифри: " + ageText);
                continue;
            }

            int age = Integer.parseInt(ageText);
            if (age < 15 || age > 19) {
                System.out.println("Невалиден запис (ред " + i + "): възрастта трябва да е между 15 и 19: " + age);
                continue;
            }

            
            if (!isValidCourse(course)) {
                System.out.println("Невалиден запис (ред " + i + "): невалиден курс: " + course);
                continue;
            }

            participants.add(new Participant(name, email, age, course));
        }

            

        System.out.println("\n Всички приети участници");
        if (participants.isEmpty()) {
            System.out.println(" Няма приети участници.");
        } else {
            for (Participant p : participants) {
                p.print();
            }
        }

        System.out.println("\n Брой приети участници: " + participants.size());

        System.out.println("\n Участници в курс Java ");
        boolean hasJava = false;
        for (Participant p : participants) {
            if (p.getCourse().equals("Java")) {
                p.print();
                hasJava = true;
            }
        }
        if (!hasJava) {
            System.out.println(" Няма записани участници за курс Java.");
        }

        if (participants.isEmpty()) {
            System.out.println("\n Средна възраст: 0.00");
        } else {
            int totalAge = 0;
            for (Participant p : participants) {
                totalAge += p.getAge();
            }
            double averageAge = (double) totalAge / participants.size();
            System.out.printf("%nСредна възраст: %.2f%n", averageAge);
        }

        System.out.print("\n xВъведете име за търсене: ");
        String searchQuery = scanner.nextLine().trim().toLowerCase();

        System.out.println(" Резултати от търсенето ");
        boolean found = false;
        for (Participant p : participants) {
            if (p.getName().toLowerCase().contains(searchQuery)) {
                p.print();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Няма намерени участници.");
        }

        scanner.close();

    }
    private static boolean isValidCourse(String course) {
        return course.equals("Java") || course.equals("SQL") || course.equals("Python");
    }

}