package lab.lab4;
import java.util.Scanner;

class InvalidGradeException extends Exception {
    public InvalidGradeException(String message) {
        super(message);
    }
}

public class StudentGrades {
    
    public static void checkGrade(int grade) throws InvalidGradeException {
        if (grade < 2 || grade > 6) {
            throw new InvalidGradeException("Оценката трябва да е между 2 и 6!");
        }
        System.out.println("Успешно въведена оценка: " + grade);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Система за оценки");
        System.out.println("За изход от програмата въведете 0.");

        while (true) {
            System.out.print("Въведете оценка: ");
            
            if (!scanner.hasNextInt()) {
                System.out.println("Моля, въведете число.");
                scanner.next();
                continue;
            }
            
            int grade = scanner.nextInt();

            if (grade == 0) {
                System.out.println("Край на програмата.");
                break;
            }

            try {
                checkGrade(grade);
            } catch (InvalidGradeException e) {
                System.out.println("Грешка: " + e.getMessage());
            }
        }
        
        scanner.close();
    }
}
