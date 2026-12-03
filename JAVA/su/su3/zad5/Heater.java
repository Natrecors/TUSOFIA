package su3.zad5;

public class Heater extends Appliance implements Serviceable {
    public Heater(String brand, double powerKW) {
        super(brand, powerKW);
    }

    @Override
    public double calculateEnergyCost(double hours) {
        return powerKW * hours * 0.30;
    }

    @Override
    public void performService() {
        System.out.println("Извършено обслужване на нагревател " + brand);
    }

    @Override
    public double getServiceCost() {
        return 120.0;
    }
}