// It's for printing the total of XOR of the array elements Leetcode 1863

class SumofAllSubsetXORTotals {

    public static int subsetXORSum(int[] nums) {
        return backtrack(nums, 0, 0);
    }

    public static int backtrack(int[] nums, int index, int currXor) {
        if (index == nums.length) {
            return currXor;
        }

        int sumWithout = backtrack(nums, index + 1, currXor);

        int sumWith = backtrack(nums, index + 1, currXor ^ nums[index]);

        return sumWith + sumWithout;
    }

    public static void main(String args[]) {
        int arr[] = {1, 3};
        System.out.println(subsetXORSum(arr));
    }
}
