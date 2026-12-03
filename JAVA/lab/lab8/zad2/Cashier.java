package lab.lab8.zad2;

public class Cashier extends Thread {
    private final TicketOffice office;
    private int sold = 0;

    public Cashier(String name, TicketOffice office) {
        super(name);
        this.office = office;
    }

    @Override
    public void run() {
        for (int i = 0; i < 20; i++) {
            if (office.sell()) {
                sold++;
            }
        }
        System.out.println(getName() + " продаде " + sold + " билета.");
    }

    public int getSold() {
        return sold;
    }
}
