package su3.zad4;

public class Main {
    public static void main(String[] args) {
        SportsEquipment[] equipment = new SportsEquipment[6];
        equipment[0] = new Bicycle("Градски велосипед");
        equipment[1] = new Bicycle("Планински велосипед");
        equipment[2] = new Bicycle("Шосеен велосипед");
        equipment[3] = new Skis("Алпийски ски");
        equipment[4] = new Skis("Ски бягане");
        equipment[5] = new Skis("Свободен стил ски");

        int days = 2;
        SportsEquipment cheapest = equipment[0];

        System.out.println("Цени за наем за " + days + " дни");
        for (SportsEquipment eq : equipment) {
            double price = eq.calculateRentalPrice(days);
            System.out.printf("Предмет: %s | Цена: %.2f лв.%n", eq.name, price);
            if (price < cheapest.calculateRentalPrice(days)) {
                cheapest = eq;
            }
        }
        System.out.println("\nНай-евтин предмет: " + cheapest.name);

        System.out.println("\nРабота с резервации");
        Reservable[] reservableEquipment = new Reservable[6];
        for (int i = 0; i < equipment.length; i++) {
            reservableEquipment[i] = (Reservable) equipment[i];
        }

        reservableEquipment[0].reserve();
        reservableEquipment[3].reserve();
        
        reservableEquipment[0].returnEquipment();

        System.out.println("Наличности:");
        for (int i = 0; i < reservableEquipment.length; i++) {
            System.out.printf("%s: %s%n", equipment[i].name, 
                    reservableEquipment[i].isAvailable() ? "Свободен" : "Резервиран");
        }

        System.out.println("\nПроба за изключение");
        try {
            reservableEquipment[3].reserve();
        } catch (IllegalStateException e) {
            System.out.println("Възникна грешка: " + e.getMessage());
        }
    }
}