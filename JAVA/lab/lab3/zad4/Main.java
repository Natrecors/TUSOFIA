package lab.lab3.zad4;


public class Main {
    public static void main(String[] args) {
        LibraryItem[] items = new LibraryItem[6];
        items[0] = new Book("Java Основи", 2021, "Иван Иванов");
        items[1] = new Book("Структури от данни", 2019, "Петър Петров");
        items[2] = new Book("Алгоритми", 2020, "Мария Попова");
        items[3] = new DVD("Матрицата", 1999, 136);
        items[4] = new DVD("Генезис", 2010, 148);
        items[5] = new DVD("Интерстелар", 2014, 169);

        System.out.println("Такси за 3 дни просрочие");
        for (LibraryItem item : items) {
            System.out.printf("Заглавие: %s, Такса: %.2f лв.%n", item.getTitle(), item.calculateLateFee(3));
        }

        Borrowable[] borrowableItems = new Borrowable[6];
        for (int i = 0; i < items.length; i++) {
            borrowableItems[i] = (Borrowable) items[i];
        }

        borrowableItems[0].borrowItem();
        borrowableItems[3].borrowItem();
        
        borrowableItems[0].returnItem();

        System.out.println("\nНаличност на материалитe");
        for (int i = 0; i < borrowableItems.length; i++) {
            System.out.printf("Заглавие: %s, Наличен: %b%n", 
                items[i].getTitle(), borrowableItems[i].isAvailable());
        }
    }
}
