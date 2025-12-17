// Leetcode 2461

import java.util.*;

class MaximumSumOfDistinctSubarraysWithLengthK {

    public static long maximumSubarraySum(int[] nums, int k) {
        long res = 0;
        long windowSum = 0;

        Map<Integer, Integer> freq = new HashMap<>();

        for (int right = 0; right < nums.length; right++) {
            int x = nums[right];
            windowSum += x;
            freq.put(x, freq.getOrDefault(x, 0) + 1);

            if (right >= k) {
                int leftVal = nums[right - k];
                windowSum -= leftVal;

                int cnt = freq.get(leftVal);
                if (cnt == 1) {
                    freq.remove(leftVal);
                } else {
                    freq.put(leftVal, cnt - 1);
                }
            }

            if (right >= k - 1) {
                if (freq.size() == k) {
                    res = Math.max(res, windowSum);
                }
            }
        }

        return res;
    }

    public static void main(String args[]) {
        int nums[] = {1, 5, 4, 2, 9, 9, 9};
        int k = 3;
        System.out.println(maximumSubarraySum(nums, k));
    }
}
