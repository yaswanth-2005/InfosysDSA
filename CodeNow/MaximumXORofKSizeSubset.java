public class MaximumXORofKSizeSubset {

    static int maxXor = 0;

    public static void findMaxXorK(int[] arr, int index, int currXor, int count, int k) {
        if(count == k) {
            maxXor = Math.max(maxXor, currXor);
            return;
        }

        if(index == arr.length) {
            return;
        }

        findMaxXorK(arr, index + 1, currXor ^ arr[index], count + 1, k);

        findMaxXorK(arr, index + 1, currXor, count, k);

    }

    public static void main(String[] args) {
        int[] arr = {2, 4, 5};
        int k = 2;

        maxXor = 0;
        findMaxXorK(arr, 0, 0, 0, k);
        System.out.println("Maximum XOR of " + k + " elements is: " + maxXor);
    }
}
