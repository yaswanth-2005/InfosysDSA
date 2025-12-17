public class MaximumAbsSumofAnySubArray1749 {
    public static void main(String[] args) {
        int[] nums = {2, -5, 1, -4, 3, -2};

        int max = 0;
        int min = 0;
        int curr = 0;

        for(int n : nums) {
            curr += n;
            max = Math.max(max, curr);
            min = Math.min(min, curr);
        }

        System.out.println(max - min);
    }
}
