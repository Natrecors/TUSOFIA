package lab.lab4;

public class PriceProcessor {
    public static void main(String[] args) {
        String[] prices = {"12.50", "7.90", "abc", "18.00", "-3.20", "5.50", "invalid"};
        
        int validCount = 0;
        int invalidCount = 0;
        double sum = 0.0;

        for (String priceStr : prices) {
            try {
                double price = Double.parseDouble(priceStr);
                
                if (price <= 0) {
                    System.out.println("Невалидна стойност (цена <= 0): " + priceStr);
                    invalidCount++;
                } else {
                    sum += price;
                    validCount++;
                }
            } catch (NumberFormatException e) {
                System.out.println("Невалиден формат: " + priceStr);
                invalidCount++;
            }
        }

        System.out.println("\nСтатистика");
        System.out.println("Брой успешно обработени цени: " + validCount);
        System.out.println("Брой невалидни стойности: " + invalidCount);

        if (validCount > 0) {
            double average = sum / validCount;
            System.out.printf("Средна цена: %.2f\n", average);
        } else {
            System.out.println("Няма валидни цени за изчисляване на средна стойност.");
        }
    }
}