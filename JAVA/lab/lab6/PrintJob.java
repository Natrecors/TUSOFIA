package lab.lab6;

public abstract class PrintJob {
    private String documentCode;
    private String authorName;
    private String fileName;
    private int pages;
    private int copies;

    public PrintJob(String documentCode, String authorName, String fileName, int pages, int copies) {
        this.documentCode = documentCode;
        this.authorName = authorName;
        this.fileName = fileName;
        this.pages = pages;
        this.copies = copies;
    }

    public String getDocumentCode() {
        return documentCode;
    }

    public String getAuthorName() {
        return authorName;
    }

    public String getFileName() {
        return fileName;
    }

    public int getPages() {
        return pages;
    }

    public int getCopies() {
        return copies;
    }

    public abstract double calculatePrice();

    @Override
    public String toString() {
        return String.format("[%s] Файл: %s | Автор: %s | Страници: %d | Копия: %d | Цена: %.2f €", documentCode, fileName, authorName, pages, copies, calculatePrice());
    }
}