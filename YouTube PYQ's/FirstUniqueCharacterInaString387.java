import java.util.Scanner;

public class FirstUniqueCharacterInaString387 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        char[] arr = s.toCharArray();
        int[] freq = new int[128];

        for(char c : arr) {
            freq[c]++;
        }

        for(int i = 0; i<arr.length; i++) {
            if(freq[arr[i]] == 1) {
                System.out.println(i);
                return;
            }
        }

        System.out.println(-1);
    }
}
