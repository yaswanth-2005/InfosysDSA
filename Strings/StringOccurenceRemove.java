
// You are given a string "number" representing a positive
// integer and a character digit. Return the resulting string after
// removing exactly one occurrence of digit from number(such
// that the value of the resulting string in decimal form is
// maximized) The test cases are generated such that digit
// occurs at least once in the number.
// I/P : number = "1321"
// digit ='1"
// 0/P: 321
class StringOccurenceRemove {

    public static void main(String args[]) {
        // Scanner sc = new Scanner(System.in); 
        String str = "1321";
        char d = '1';
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == d) {
                String temp = str.substring(0, i) + str.substring(i + 1);
                int val = Integer.parseInt(temp);

                if (val > max) {
                    max = val;
                }
            }
        }

        System.out.println(max);

    }
}
