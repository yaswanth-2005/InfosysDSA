//02. Find longest even length substring
//        Problem statement
//        You are given a function,
//        int FindLongestSubstring(char* s, int n);
//        The function accepts a string 's' of length n. The string 's' consists
//        of digits varying from 0-9. Implement a function to find longest
//        even length substring Of string such that the length Of the
//        substring is 2k digits and sum of left k digits is equal to the sum of
//        right k digits and return the length of the substring found.
//        Note : Return O if no such substring is possible with given
//        condition.

import java.util.*;
public class LongestEvenLengthSubstring {

    public static int findLongestSubstring(String s, int n) {
        for(int len = n; len >= 2; len--) {
            if(len % 2 != 0) {
                continue;
            }

            for(int i = 0; i < n - len; i++) {
                int leftSum = 0;
                int rightSum = 0;

                for(int k = 0; k < len / 2; k++) {
                    leftSum += s.charAt(i + k) - '0';
                    rightSum += s.charAt(i + k + len / 2) - '0';
                }

                if(leftSum == rightSum) {
                    return len;
                }
            }
        }

        return 0;
    }

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int n = s.length();

        System.out.println(findLongestSubstring(s, n));
    }
}
