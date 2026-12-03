package lab.lab3.zad4;

public abstract class LibraryItem {
    protected String title;
    protected int year;

    public LibraryItem(String title, int year) {
        this.title = title;
        this.year = year;
    }

    public abstract double calculateLateFee(int daysLate);

    public String getTitle() {
        return title;
    }
}
