public class ArrayTasks {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 10};
        int n = arr.length;

        double[] res = new double[4];
        
        int count1 = 0;
        for (int i = 0; i < n - 1; i++) {
            if (arr[i] + arr[i+1] < 4) {
                count1++;
            }
        }
        res[0] = count1;

        double sumEven = 0;
        int countEven = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] % 2 == 0) {
                sumEven += arr[i];
                countEven++;
            }
        }
        res[1] = (countEven > 0) ? (sumEven / countEven) : 0.0;
        
        double sum3 = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] > i) {
                sum3 += arr[i];
            }
        }
        res[2] = sum3;

        int count4 = 0;
        for (int i = 1; i < n - 1; i++) {
            if (arr[i] > arr[i-1] && arr[i] > arr[i+1]) {
                count4++;
            }
        }
        res[3] = count4;
        
        System.out.print("Втори масив (резултат): [");
        for (int i = 0; i < res.length; i++) {
            System.out.print(res[i]);
            if (i < res.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}
