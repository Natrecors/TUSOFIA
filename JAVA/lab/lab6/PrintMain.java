package lab.lab6;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;


public class PrintMain {

    private static List<PrintJob> allDocuments = new ArrayList<>();
    private static Queue<PrintJob> printQueue = new LinkedList<>();
    private static Deque<PrintJob> printedStack = new ArrayDeque<>();

    public static void main(String[] args) {

        addDocument(new BlackWhiteJob("DOC-101", "Иван Петров", "dogovor.pdf", 5, 2));
        addDocument(new ColorJob("DOC-205", "Мария Георгиева", "prezentacia.pptx", 12, 1));
        addDocument(new BlackWhiteJob("DOC-330", "Георги Димитров", "faktura.docx", 2, 3));
        addDocument(new ColorJob("DOC-99", "Елена Стоянова", "broshura.pdf", 4, 10)); 

        showAllDocuments();

        System.out.println("\nСтартиране на печат");
        printNextDocument();
        printNextDocument();

        showPrintedDocuments();

        System.out.println("\n Повторен печат");
        reprintLastDocument();

        showPrintedDocuments();

        System.out.println("\n Продължаване на печата");
        printNextDocument();
        printNextDocument();
    }

    public static void addDocument(PrintJob job) {
        if (isValidCode(job.getDocumentCode())) {
            allDocuments.add(job);
            printQueue.offer(job);
            System.out.println("Успешно добавен документ: " + job.getDocumentCode());
        } else {
            System.out.println("Грешка: Невалиден код на документ (" + job.getDocumentCode() + "). Очакван формат: DOC-XXX");
        }
    }
        public static void showAllDocuments() {
        System.out.println("\n Всички регистрирани документи");
        if (allDocuments.isEmpty()) {
            System.out.println("Няма регистрирани документи.");
            return;
        }
        for (PrintJob job : allDocuments) {
            System.out.println(job);
        }
    }
    public static boolean isValidCode(String code) {
        return code != null && code.matches("^DOC-\\d{3}$");
    }

    public static void printNextDocument() {
        PrintJob nextJob = printQueue.poll();
        if (nextJob == null) {
            System.out.println("Опашката за печат е празна.");
            return;
        }
        printedStack.push(nextJob);
        System.out.printf("Отпечатан: %s (%s) | Дължима сума: %.2f €%n",
                nextJob.getDocumentCode(), nextJob.getFileName(), nextJob.calculatePrice());
    }

    public static void showPrintedDocuments() {
        System.out.println("\nОтпечатани документи (Стек - последно отпечатаните са най-отгоре)");
        if (printedStack.isEmpty()) {
            System.out.println("Все още няма отпечатани документи.");
            return;
        }
        for (PrintJob job : printedStack) {
            System.out.println(job);
        }
    }

    public static void reprintLastDocument() {
        if (printedStack.isEmpty()) {
            System.out.println("Няма отпечатани документи за повторен печат.");
            return;
        }
        PrintJob lastPrinted = printedStack.pop();
        printQueue.offer(lastPrinted);
        System.out.println("Документ " + lastPrinted.getDocumentCode() + " е върнат в края на опашката за повторен печат.");
    }
}