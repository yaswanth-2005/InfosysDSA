// Printing all the subsets of an array (Power set)

import java.util.*;

class Subsets78 {

    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        backtrack(nums, 0, current, result);
        return result;
    }

    public void backtrack(int[] nums, int index,
            List<Integer> current,
            List<List<Integer>> result) {

        if (index == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }

        backtrack(nums, index + 1, current, result);

        current.add(nums[index]);
        backtrack(nums, index + 1, current, result);

        // Removing for Backtracking purpose..
        current.remove(current.size() - 1);
    }

    public static void main(String[] args) {

        int[] nums = {1, 3, 4};

        Subsets78 sol = new Subsets78();
        List<List<Integer>> subsets = sol.subsets(nums);

        System.out.println("All subsets are:");
        for (List<Integer> subset : subsets) {
            System.out.println(subset);
        }
    }
}
