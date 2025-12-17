public class CountPalindromicStrings {

    static int countPalin(String str) {
        String[] words = str.split(" ");
        int count = 0 ;

        for(String word : words) {
            if(checkPalindrome(word)) {
                count++;
            }
        }

        return count;
    }

    static boolean checkPalindrome(String str) {

        int n = str.length();
        str = str.toLowerCase();

        for(int i = 0; i < n / 2; i++) {
            if(str.charAt(i) != str.charAt(n - i - 1)) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        System.out.println(countPalin("Madam "
                + "Arora teaches malayalam"));

        System.out.println(countPalin("Nitin "
                + "speaks malayalam"));
    }
}
