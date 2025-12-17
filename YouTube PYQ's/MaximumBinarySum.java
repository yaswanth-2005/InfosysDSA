//Problem Statement: Maximum Binary SumDescription:You are given $t$ lines of input. Each line contains two binary strings,
// $A$ and $B$.Your task is to:Convert the binary strings $A$ and $B$ into their
// decimal (integer) equivalents.Calculate the sum of these two decimal numbers for each line.
// Compare the sums from all lines to find the maximum sum.Convert this maximum sum back into a binary string and print it.
// Input Format:The first line contains an integer $t$, representing the number of test cases (lines of pairs).
// Each of the next $t$ lines contains two space-separated binary strings, $A$ and $B$.
// Output Format:Output a single binary string representing the maximum sum found.
// Sample Test Cases & ExplanationTest Case 1Input:Plaintext
//         3
//        101 100
//        110 10
//        1000 11
//Output:Plaintext1011

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MaximumBinarySum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int n = sc.nextInt();

        List<List<String>> list = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            List<String> list1 = new ArrayList<>();
            list1.add(sc.next());
            list1.add(sc.next());
            list.add(list1);
        }

        int maxSum = 0;

        for(List<String> l : list) {
            int v1 = Integer.parseInt(l.get(0), 2);
            int v2 = Integer.parseInt(l.get(1), 2);

            maxSum = Math.max(maxSum, v1 + v2);
        }

        System.out.println(Integer.toBinaryString(maxSum));
    }
}
