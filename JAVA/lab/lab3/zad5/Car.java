package lab.lab3.zad5;


public class Car extends Vehicle implements Serviceable {
    public Car(String brand, int maxSpeed) {
        super(brand, maxSpeed);
    }

    @Override
    public double calculateTripCost(double distance) {
        return (distance / 100.0) * 7.0 * 2.60;
    }

    @Override
    public void performService() {
        System.out.println("Извършено обслужване на автомобил: " + brand);
    }

    @Override
    public double getServiceCost() {
        return 250.0;
    }
}