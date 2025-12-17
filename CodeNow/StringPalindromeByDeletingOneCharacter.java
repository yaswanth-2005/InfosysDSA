// https://leetcode.com/problems/valid-palindrome-ii/

public class StringPalindromeByDeletingOneCharacter {

    public static boolean isPalindrome(String str, int i, int j) {
        while (i < j) {
            if (str.charAt(i) != str.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }

        return true;
    }

    public static void main(String[] args) {
        String s = "abac";
        int i = 0;
        int j = s.length() - 1;
        int count = 0;

        while (i < j) {
            if (s.charAt(i) == s.charAt(j)) {
                i++;
                j--;
            } else {
                System.out.println(isPalindrome(s, i + 1, j) || isPalindrome(s, i, j - 1));
                return;
            }
        }

        System.out.println("True");
    }
}
