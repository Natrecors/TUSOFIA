package lab.lab6;
public class BlackWhiteJob extends PrintJob {
    private static final double PRICE_PER_PAGE = 0.10;

    public BlackWhiteJob(String documentCode, String authorName, String fileName, int pages, int copies) {
        super(documentCode, authorName, fileName, pages, copies);
    }

    @Override
    public double calculatePrice() {
        return getPages() * getCopies() * PRICE_PER_PAGE;
    }

    @Override
    public String toString() {
        return "Черно-бял печат ->" + super.toString();
    }
}