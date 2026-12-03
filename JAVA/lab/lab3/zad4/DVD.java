package lab.lab3.zad4;


public class DVD extends LibraryItem implements Borrowable {
    private int duration;
    private boolean available;

    public DVD(String title, int year, int duration) {
        super(title, year);
        this.duration = duration;
        this.available = true;
    }

    @Override
    public double calculateLateFee(int daysLate) {
        return daysLate * 1.00;
    }

    @Override
    public void borrowItem() {
        if (available) available = false;
    }

    @Override
    public void returnItem() {
        available = true;
    }

    @Override
    public boolean isAvailable() {
        return available;
    }
}
