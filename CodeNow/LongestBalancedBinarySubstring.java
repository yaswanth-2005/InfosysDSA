//Here is the Java solution for finding the Longest Balanced Binary Substring (where the count of 0s equals the count of 1s).??

import java.util.*;
public class LongestBalancedBinarySubstring {
    public static void main(String[] args) {
        String s = "011011";

        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        int currSum = 0;
        int maxLen = 0;

        for(int i = 0; i < s.length(); i++) {
            if(s.charAt(i) == '0') {
                currSum = currSum - 1;
            } else {
                currSum = currSum + 1;
            }

            if(map.containsKey(currSum)) {
                int prevIndex = map.get(currSum);
                int currLen = i - prevIndex;

                maxLen = Math.max(maxLen, currLen);
            } else {
                map.put(currSum, i);
            }
        }

        System.out.println(maxLen);
    }
}
