package su3.zad1;

public class Running extends Activity {
    public Running(String name, int durationMinutes) {
        super(name, durationMinutes);
    }

    @Override
    public double calculateCalories() {
        return durationMinutes * 9.0;
    }
}