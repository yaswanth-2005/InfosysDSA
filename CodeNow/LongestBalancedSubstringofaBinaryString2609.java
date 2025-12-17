public class LongestBalancedSubstringofaBinaryString2609 {
    public static void main(String[] args) {
        String s = "01000111";
        int n = s.length();
        int maxLen = 0;
        int i = 0;

        while(i < n) {
            int ones = 0;
            int zeros = 0;

            while( i < n && s.charAt(i) == '0') {
                zeros++;
                i++;
            }

            while(i < n && s.charAt(i) == '1') {
                ones++;
                i++;
            }

            maxLen = Math.max(maxLen, 2 * Math.min(ones, zeros));
        }

        System.out.println(maxLen);
    }
}
