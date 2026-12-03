package su3.zad4;

public class Bicycle extends SportsEquipment implements Reservable {
    public Bicycle(String name) {
        super(name);
    }

    @Override
    public double calculateRentalPrice(int days) {
        return days * 15.0;
    }

    @Override
    public void reserve() {
        if (!available) throw new IllegalStateException("Велосипедът вече е резервиран!");
        available = false;
    }

    @Override
    public void returnEquipment() {
        if (available) throw new IllegalStateException("Велосипедът вече е наличен (не е бил резервиран)!");
        available = true;
    }

    @Override
    public boolean isAvailable() {
        return available;
    }
}