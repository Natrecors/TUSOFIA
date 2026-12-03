package su3.zad1;

public class Main {
    public static void main(String[] args) {
        Activity[] activities = new Activity[5];
        activities[0] = new Running("Утринно бягане", 30);
        activities[1] = new Running("Спринт", 15);
        activities[2] = new Running("Маратон", 120);
        activities[3] = new Swimming("Свободен стил", 45);
        activities[4] = new Swimming("Гръб", 60);

        Activity maxCaloriesActivity = activities[0];

        System.out.println("Списък с дейности");
        for (Activity activity : activities) {
            activity.printInfo();
            if (activity.calculateCalories() > maxCaloriesActivity.calculateCalories()) {
                maxCaloriesActivity = activity;
            }
        }

        System.out.println("\nДейност с най-много изгорени калории:");
        maxCaloriesActivity.printInfo();

        System.out.println("\nПроба за изключение");
        try {
            Activity invalidRunning = new Running("Грешно бягане", 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Грешка при създаване: " + e.getMessage());
        }
    }
}