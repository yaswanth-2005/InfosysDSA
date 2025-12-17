import java.util.Scanner;

public class CountCommas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long N = sc.nextLong();
        long commas = 0;

        for(int digits = 4; digits <= 19; digits++) {
            long start = (long)Math.pow(10, digits - 1);

            if(start > N)
                break;

            long end = Math.min(N, (long) Math.pow(10, digits) - 1);

            long count = end - start + 1;
            commas += count * ((digits - 1) / 3);
        }

        System.out.println(commas);
    }
}
