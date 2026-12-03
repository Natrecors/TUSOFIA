package SAA.lab2;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Въведете размера на квадратната матрица N: ");
        int n = scanner.nextInt();

        int[][] a = new int[n][n];

        System.out.println("Въведете елементите на матрицата:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = scanner.nextInt();
            }
        }
        int size = (n % 2 == 0) ? (2 * n) : (2 * n - 1);
        
        int[] b = new int[size];
        int index = 0; 

        for (int i = 0; i < n; i++) {
            b[index] = a[i][i];
            index++;
            
            if (i != n - 1 - i) {
                b[index] = a[i][n - 1 - i];
                index++;
            }
        }

        System.out.print("Едномерен масив от диагоналите (Подточка А): ");
        for (int i = 0; i < size; i++) {
            System.out.print(b[i] + " ");
        }
        System.out.println();

        int posCount = 0;
        int negCount = 0;
        
        for (int i = 0; i < size; i++) {
            if (b[i] > 0) {
                posCount++;
            } else if (b[i] < 0) {
                negCount++;
            }
        }
        long pairsCount = (long) posCount * negCount;

        System.out.println("Брой двойки с различен знак (Подточка Б): " + pairsCount);

        scanner.close();
    }
}