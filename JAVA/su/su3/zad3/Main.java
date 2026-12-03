package su3.zad3;

public class Main {
    public static void main(String[] args) {
        CourseParticipant[] participants = new CourseParticipant[5];
        participants[0] = new OnlineParticipant("Иван", 50, 5);
        participants[1] = new OnlineParticipant("Мария", 60, 3);
        participants[2] = new ClassroomParticipant("Петър", 40, 10);
        participants[3] = new ClassroomParticipant("Георги", 45, 15);
        participants[4] = new ClassroomParticipant("Елена", 70, 5);

        CourseParticipant bestParticipant = participants[0];

        System.out.println("Резултати на участниците");
        for (CourseParticipant p : participants) {
            double finalScore = p.calculateFinalScore();
            System.out.printf("Участник: %s | Крайни точки: %.2f%n", p.name, finalScore);
            
            if (finalScore > bestParticipant.calculateFinalScore()) {
                bestParticipant = p;
            }
        }

        System.out.println("\nУчастник с най-висок резултат: " + bestParticipant.name);

        System.out.println("\nПроба за изключение");
        String badInput = "осемдесет";
        try {
            int baseScore = Integer.parseInt(badInput);
            System.out.println("Въведени точки: " + baseScore);
        } catch (NumberFormatException e) {
            System.out.println("Грешка: Невалиден формат за число (" + badInput + ")");
        }
    }
}