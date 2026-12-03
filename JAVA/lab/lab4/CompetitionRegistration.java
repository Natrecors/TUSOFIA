package lab.lab4;


class AgeRestrictionException extends Exception {
    public AgeRestrictionException(String message) {
        super(message);
    }
}

public class CompetitionRegistration {
public static void registerParticipant(String name, int age) throws AgeRestrictionException {
        if (age < 18) {
            throw new AgeRestrictionException("Лицето " + name + " е на " + age + " години. Минималната възраст е 18!");
        }
        
        System.out.println("Успешна регистрация за: " + name + " (" + age + " г.)");
    }

    public static void main(String[] args) {

        String[] participants = {"Иван Иванов", "Петър Петров", "Мария Георгиева", "Елена Димитрова", "Георги Тодоров"};
        int[] ages = {20, 16, 22, 17, 18};

        System.out.println("Започване на регистрациите");

        for (int i = 0; i < participants.length; i++) {
            try {
                registerParticipant(participants[i], ages[i]);
            } catch (AgeRestrictionException e) {
                System.out.println("ОТКАЗАНА РЕГИСТРАЦИЯ: " + e.getMessage());
            }
        }
        
        System.out.println("Регистрациите приключиха");
    }
}