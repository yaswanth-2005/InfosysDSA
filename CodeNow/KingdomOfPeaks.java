public class KingdomOfPeaks {
    public static void main(String[] args) {
        int n = 8;
        int[] arr = {1, 3, 5, 4, 2, 1, 2, 3};
        int count = 0;

        for (int i = 1; i < n - 1; i++) {
            if (arr[i] > arr[i - 1] && arr[i] > arr[i + 1]) {
                count++;
            }
        }

        System.out.println(count);
    }
}
