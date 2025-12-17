import java.util.*;
import java.io.*;

public class GoodSubsequenceInGCD {

    public static int gcd(int num1, int num2) {
        while (num2 != 0) {
            int remainder = num1 % num2;
            num1 = num2;
            num2 = remainder;
        }
        return num1;
    }

    public static int get_ans(int n, int[] a, int p, int q, int[][] queries) {
        int count = 0;

        for (int k = 0; k < queries.length; k++) {
            int i = queries[k][0] - 1;
            int j = queries[k][1];
            a[i] = j;

            List<Integer> divisible = new ArrayList<>();

            for (int x : a) {
                if (x % p == 0) {
                    divisible.add(x);
                }
            }

            if (divisible.isEmpty())
                continue;

            Set<Integer> possibleGCDs = new HashSet<>(divisible);
            for (int num : divisible) {
                Set<Integer> newGCDs = new HashSet<>();
                for (int g : possibleGCDs) {
                    newGCDs.add(gcd(num, g));
                }
                possibleGCDs.addAll(newGCDs);
            }

            if (possibleGCDs.contains(p))
                count++;
        }

        return count;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(br.readLine());
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = Integer.parseInt(br.readLine().trim());

        int p = Integer.parseInt(br.readLine());
        int q = Integer.parseInt(br.readLine());
        int numCols = Integer.parseInt(br.readLine());

        int[][] queries = new int[q][2];
        for (int i = 0; i < q; i++) {
            queries[i][0] = Integer.parseInt(sc.next());
            queries[i][1] = Integer.parseInt(sc.next());
        }
        System.out.println(" Count is : " + get_ans(n, a, p, q, queries));
    }
}