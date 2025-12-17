
import java.util.*;

class LongestSubstringWithoutRepeatingCharacters {

    public static void main(String args[]) {
        String s = "abcabcbb";
        int left = 0, maxCount = 0;
        Map<Character, Integer> temp = new HashMap<>();

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);

            if (temp.containsKey(ch) && temp.get(ch) >= left) {
                left = temp.get(ch) + 1;
            }

            temp.put(ch, right);
            maxCount = Math.max(maxCount, right - left + 1);
        }

        System.out.println(maxCount);
    }
}
