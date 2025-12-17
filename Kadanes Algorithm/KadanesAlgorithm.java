
class KadanesAlgorithm {

    public static void main(String args[]) {
        int arr[] = {-2, -3, 4, -1, -2, 1, 5, -3};
        int n = arr.length;

        // Maximum sum of subarray ending at current position
        int maxEnding = arr[0];

        // Stores the result (maximum sum found so far)
        int res = arr[0];

        for (int i = 1; i < n; i++) {

            // Either extend the previous subarray or start 
            // new from current element
            maxEnding = Math.max(maxEnding + arr[i], arr[i]);

            // Update result if the new subarray sum is larger
            res = Math.max(res, maxEnding);
        }

        System.out.println(res);
    }
}
