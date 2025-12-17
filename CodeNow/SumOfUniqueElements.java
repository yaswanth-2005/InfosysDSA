import java.util.*;
public class SumOfUniqueElements {
    public static void main(String args[]) {
        int nums[] = {1,2,3,2};
        int sum = 0;

        Map<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        for(int num : nums) {
            if(map.get(num) == 1) {
                sum += num;
            }
        }

        System.out.println(sum);
    }
}
