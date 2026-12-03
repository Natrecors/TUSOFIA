package su3.zad4;

public abstract class SportsEquipment {
    public String name;
    protected boolean available;

    public SportsEquipment(String name) {
        this.name = name;
        this.available = true; 
    }

    public abstract double calculateRentalPrice(int days);
}