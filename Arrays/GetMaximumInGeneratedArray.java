
import java.util.*;

class GetMaximumInGeneratedArray {

    public static int getMaximumGenerated(int n) {
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }

        int[] nums = new int[n + 1];
        nums[0] = 0;
        nums[1] = 1;

        int max = 1;

        for (int i = 1; i <= n / 2; i++) {
            int evenIndex = 2 * i;
            int oddIndex = 2 * i + 1;

            if (evenIndex <= n) {
                nums[evenIndex] = nums[i];
                if (nums[evenIndex] > max) {
                    max = nums[evenIndex];
                }
            }

            if (oddIndex <= n) {
                nums[oddIndex] = nums[i] + nums[i + 1];
                if (nums[oddIndex] > max) {
                    max = nums[oddIndex];
                }
            }
        }

        return max;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // getMaximumGenerated(n);
        System.out.println(getMaximumGenerated(n));
    }
}
