import java.util.*;

public class LargestNumber179 {
    public static void main(String[] args) {
        int[] nums = {3, 30, 34, 5, 9};

        String str[] = new String[nums.length];

        for (int i = 0; i < nums.length; i++) {
            str[i] = String.valueOf(nums[i]);
        }

        Arrays.sort(str, (a, b) -> (b + a).compareTo(a + b));

        if(str[0].equals("0")) {
            System.out.println("0");
            return;
        }

        StringBuilder sb = new StringBuilder();

        for(String s : str) {
            sb.append(s);
        }

        System.out.println(sb.toString());
    }
}
