import java.util.*;

public class CandyDistributionDielmma {
    public static void main(String[] args) {
//        int[] arr = {2, 1, 2, 1};
        int[] arr = {1, 2, 3};
        int n = arr.length;


        int[] freq = new int[n];
        Arrays.fill(freq, 1);

        // Left to right
       for(int i = 1; i < n; i++) {
           if(arr[i - 1] <  arr[i]) {
               freq[i] = freq[i - 1] + 1;
           }
       }

       // right to left
        for(int i = n - 2; i >= 0; i--) {
            if(arr[i] > arr[i + 1]) {
                freq[i] = Math.max(freq[i], (freq[i + 1] + 1));
            }
        }

        int sum = 0;
        for(int i : freq) {
            sum += i;
        }
        System.out.println(sum);
    }
}
