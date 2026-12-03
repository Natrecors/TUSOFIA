package su3.zad5;

public class Refrigerator extends Appliance implements Serviceable {
    public Refrigerator(String brand, double powerKW) {
        super(brand, powerKW);
    }

    @Override
    public double calculateEnergyCost(double hours) {
        return powerKW * hours * 0.35 * 0.30;
    }

    @Override
    public void performService() {
        System.out.println("Извършено почистване на фреон на хладилник " + brand);
    }

    @Override
    public double getServiceCost() {
        return 80.0;
    }
}