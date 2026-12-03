package lab.lab6;
public class ColorJob extends PrintJob {
    private static final double PRICE_PER_PAGE = 0.50;

    public ColorJob(String documentCode, String authorName, String fileName, int pages, int copies) {
        super(documentCode, authorName, fileName, pages, copies);
    }

    @Override
    public double calculatePrice() {
        return getPages() * getCopies() * PRICE_PER_PAGE;
    }

    @Override
    public String toString() {
        return "Цветен печат -> " + super.toString();
    }
}