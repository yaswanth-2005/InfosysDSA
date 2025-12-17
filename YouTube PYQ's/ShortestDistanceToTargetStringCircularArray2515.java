public class ShortestDistanceToTargetStringCircularArray2515 {
    public static void main(String[] args) {
//        String[] words = {"hello","i","am","leetcode","hello"};
        String[] words = {"i", "eat", "leetcode"};
        String target = "hello";
        int startIndex = 1;
        int n = words.length;
        int steps = 0;
        int min = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            if (words[i].equals(target)) {
                steps = Math.abs(i - startIndex);
                min = Math.min(min, steps);
                min = Math.min(min, n - steps);
            }
        }

        System.out.println(min == Integer.MAX_VALUE ? -1 : min);
    }
}
