package su3.zad4;

public class Skis extends SportsEquipment implements Reservable {
    public Skis(String name) {
        super(name);
    }

    @Override
    public double calculateRentalPrice(int days) {
        return days * 25.0;
    }

    @Override
    public void reserve() {
        if (!available) throw new IllegalStateException("Ските вече са резервирани!");
        available = false;
    }

    @Override
    public void returnEquipment() {
        if (available) throw new IllegalStateException("Ските вече са налични (не са били резервирани)!");
        available = true;
    }

    @Override
    public boolean isAvailable() {
        return available;
    }
}