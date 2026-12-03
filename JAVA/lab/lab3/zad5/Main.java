package lab.lab3.zad5;


public class Main {
    public static void main(String[] args) {
        Vehicle[] vehicles = new Vehicle[6];
        vehicles[0] = new Car("Toyota Corolla", 200);
        vehicles[1] = new Car("BMW 3", 240);
        vehicles[2] = new Car("Peugeot 307", 190);
        vehicles[3] = new ElectricCar("Tesla Model 3", 225);
        vehicles[4] = new ElectricCar("Nissan Leaf", 144);
        vehicles[5] = new ElectricCar("Hyundai Kona", 167);

        System.out.println("Разход за 200 км пътуване");
        Vehicle lowestCostVehicle = vehicles[0];

        for (Vehicle v : vehicles) {
            double cost = v.calculateTripCost(200);
            System.out.printf("Марка: %s, Разход: %.2f лв.%n", v.getBrand(), cost);
            if (cost < lowestCostVehicle.calculateTripCost(200)) {
                lowestCostVehicle = v;
            }
        }

        System.out.printf("%nПревозно средство с най-нисък разход: %s (%.2f лв.)%n", lowestCostVehicle.getBrand(), lowestCostVehicle.calculateTripCost(200));

        Serviceable[] serviceableVehicles = new Serviceable[6];
        for (int i = 0; i < vehicles.length; i++) {
            serviceableVehicles[i] = (Serviceable) vehicles[i];
        }

        System.out.println("\nОбслужване");
        for (Serviceable sv : serviceableVehicles) {
            sv.performService();
            System.out.printf("Цена за обслужване: %.2f лв.%n", sv.getServiceCost());
        }
    }
}