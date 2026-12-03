package lab.lab8.zad2;

public class TicketOffice {
    private int tickets = 50;

 
    public boolean sell() {
        if (tickets > 0) {
            tickets--;
            return true;
        }
        return false;
    }

    public int getTickets() {
        return tickets;
    }
}