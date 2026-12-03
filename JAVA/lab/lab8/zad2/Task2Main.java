package lab.lab8.zad2;

public class Task2Main {
    public static void main(String[] args) throws InterruptedException {
        TicketOffice office = new TicketOffice();

        Cashier[] cashiers = {
            new Cashier("Касиер 1", office),
            new Cashier("Касиер 2", office),
            new Cashier("Касиер 3", office),
            new Cashier("Касиер 4", office)
        };

        for (Cashier c : cashiers) {
            c.start();
        }

        int totalSold = 0;
        for (Cashier c : cashiers) {
            c.join();
            totalSold += c.getSold();
        }

        System.out.println("Общо продадени билети: " + totalSold);
        System.out.println("Оставащи билети: " + office.getTickets());
    }
}