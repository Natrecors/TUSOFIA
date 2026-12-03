package su3.zad5;

public class Main {
    public static void main(String[] args) {
        Appliance[] appliances = new Appliance[6];
        appliances[0] = new Heater("Бош", 2.0);
        appliances[1] = new Heater("Теси", 1.5);
        appliances[2] = new Heater("Елдом", 3.0);
        appliances[3] = new Refrigerator("Самсунг", 0.8);
        appliances[4] = new Refrigerator("ЛГ", 1.2);
        appliances[5] = new Refrigerator("Беко", 0.6);

        double hours = 5.0;
        Appliance lowestCostAppliance = appliances[0];

        System.out.println("Разход за електроенергия за " + hours + " часа");
        for (Appliance app : appliances) {
            double cost = app.calculateEnergyCost(hours);
            System.out.printf("Уред: %s %s | Разход: %.2f лв.%n", 
                    app.getClass().getSimpleName(), app.brand, cost);
            
            if (cost < lowestCostAppliance.calculateEnergyCost(hours)) {
                lowestCostAppliance = app;
            }
        }
        
        System.out.println("\nУред с най-нисък разход: " + 
                lowestCostAppliance.getClass().getSimpleName() + " " + lowestCostAppliance.brand);

        System.out.println("\nОбслужване на уредите");
        Serviceable[] serviceableAppliances = new Serviceable[6];
        for (int i = 0; i < appliances.length; i++) {
            serviceableAppliances[i] = (Serviceable) appliances[i];
        }

        for (Serviceable sa : serviceableAppliances) {
            sa.performService();
            System.out.printf("Цена за обслужване: %.2f лв.%n", sa.getServiceCost());
        }

        System.out.println("\nПроба за изключение");
        try {
            Appliance badAppliance = new Heater("Дефектен", 0);
        } catch (InvalidPowerException e) {
            System.out.println("Грешка при инициализация: " + e.getMessage());
        }
    }
}