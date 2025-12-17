import java.util.Scanner;

public class SubsetsRelated {
    static int maxXor = 0;

    public static void backTrack(int[] arr, int index, int count, int xor) {
        if (count > arr.length / 2)
            return;

        if (index == arr.length) {
            maxXor = Math.max(maxXor, xor);
            return;
        }

        // Exclude the element
        backTrack(arr, index + 1, count, xor);

        // Include the element
        backTrack(arr, index + 1, count + 1, xor ^ arr[index]);
    }

    public static void findMaxXor(int[] arr) {
        backTrack(arr, 0, 0, 0);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        findMaxXor(arr);

        System.out.println(maxXor);
    }
}
