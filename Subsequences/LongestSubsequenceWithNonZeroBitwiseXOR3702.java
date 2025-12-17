public class LongestSubsequenceWithNonZeroBitwiseXOR3702 {
    public static void main(String[] args) {
        int[] nums = {2, 3, 4};

        int xor = 0;
        int countZeros = 0;

        for (int n : nums) {
            xor ^= n;
            if (n == 0)
                countZeros++;
        }

        if (countZeros == nums.length) {
            System.out.println(0);
            return;
        }

        if (xor != 0) {
            System.out.println(nums.length);
            return;
        }

        System.out.println(nums.length - 1);

    }
}
