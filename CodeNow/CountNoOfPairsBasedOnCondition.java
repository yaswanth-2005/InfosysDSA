public class CountNoOfPairsBasedOnCondition {
    public static void main(String[] args) {
        int n = 5;
        int k = 4;

        int arr[] = {2, 2, 1, 7, 5};

        long count = 0;

// Brute Force solution
//        for(int i = 0; i < arr.length; i++){
//            for(int j = i + 1; j < arr.length; j++){
//                if(i < j && (arr[i] + arr[j]) % k == 0){
//                    count++;
//                }
//            }
//        }
//
//        System.out.println(count);

        // Optimal Solution
        int[] freq = new int[k];
        for (int i = 0; i < arr.length; i++) {
            int rem = arr[i] % k;
            int complement = (k - rem) % k;

            count += freq[complement];
            freq[rem]++;
        }

        System.out.println(count);
    }
}

