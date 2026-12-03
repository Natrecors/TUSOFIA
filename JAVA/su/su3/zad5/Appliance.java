package su3.zad5;

public abstract class Appliance {
    public String brand;
    protected double powerKW;

    public Appliance(String brand, double powerKW) {
        if (powerKW <= 0) {
            throw new InvalidPowerException("Мощността трябва да е положителна стойност!");
        }
        this.brand = brand;
        this.powerKW = powerKW;
    }

    public abstract double calculateEnergyCost(double hours);
}