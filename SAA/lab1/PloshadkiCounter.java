public class PloshadkiCounter {
    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 2, 3, 4, 4, 5, 5, 5, 5, 6, 7, 7};
    
        if (arr.length < 2) {
            System.out.println("Общ брой площадки: 0");
            return;
        }

        int countPloshadki = 0;
        int currentLength = 1;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] == arr[i - 1]) {
                currentLength++;
            } else {
                if (currentLength >= 2) {
                    countPloshadki++;
                    System.out.println("Площадка " + countPloshadki + " е с дължина: " + currentLength);
                }
                currentLength = 1;
            }
        }
        
        if (currentLength >= 2) {
            countPloshadki++;
            System.out.println("Площадка " + countPloshadki + " е с дължина: " + currentLength);
        }
        
        System.out.println("Общ брой площадки: " + countPloshadki);
    }
}