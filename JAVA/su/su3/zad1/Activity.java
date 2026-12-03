package su3.zad1;

public abstract class Activity {
    protected String name;
    protected int durationMinutes;

    public Activity(String name, int durationMinutes) {
        if (durationMinutes <= 0) {
            throw new IllegalArgumentException("Продължителността трябва да е положително число!");
        }
        this.name = name;
        this.durationMinutes = durationMinutes;
    }

    public abstract double calculateCalories();

    public void printInfo() {
        System.out.printf("Дейност: %s | Време: %d мин | Калории: %.2f%n", 
                name, durationMinutes, calculateCalories());
    }
}