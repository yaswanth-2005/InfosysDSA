// Given an array of n-positive elements. The sub-array sum is defined as the sum of all elements of a particular sub-array, the task is to find the sum of all unique sub-array sum. 

// Note: Unique Sub-array sum means no other sub-array will have the same sum value. 
import java.util.*;

class SumOfUniqueSubarraySums {

    static int findSubarrySum(int[] arr) {
        int res = 0;
        int count = 0;

        HashMap<Integer, Integer> map = new HashMap<>();
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = i; j < n; j++) {
                sum += arr[j];
                map.put(sum, map.getOrDefault(sum, 0) + 1);
            }
        }

        for (Map.Entry<Integer, Integer> x : map.entrySet()) {
            if (x.getValue() == 1) {
                res += x.getKey();
                count++;
            }
        }

        System.out.println("Count of Unique sub array sums: " + count);
        return res;
    }

    public static void main(String args[]) {
        int[] arr = {3, 2, 3, 1, 4};
        System.out.println(findSubarrySum(arr));
    }
}
