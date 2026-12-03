package su3.zad1;

public class Swimming extends Activity {
    public Swimming(String name, int durationMinutes) {
        super(name, durationMinutes);
    }

    @Override
    public double calculateCalories() {
        return durationMinutes * 7.0;
    }
}
