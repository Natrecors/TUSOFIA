package lab.lab3.zad4;


public class Book extends LibraryItem implements Borrowable {
    private String author;
    private boolean available;

    public Book(String title, int year, String author) {
        super(title, year);
        this.author = author;
        this.available = true;
    }

    @Override
    public double calculateLateFee(int daysLate) {
        return daysLate * 0.50;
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
