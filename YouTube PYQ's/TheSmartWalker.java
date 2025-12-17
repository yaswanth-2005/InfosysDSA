import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TheSmartWalker {

    public static int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();

        for(int i = n - 2; i >= 0; i--) {
            for(int j = 0; j < triangle.get(i).size(); j++) {
                int left = triangle.get(i + 1).get(j);
                int right = triangle.get(i + 1).get(j + 1);

                int minPath = Math.min(left, right);

                triangle.get(i).set(j, triangle.get(i).get(j) + minPath);
            }
        }

        return triangle.get(0).get(0);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter row number: ");
        int rows = sc.nextInt();

        List<List<Integer>> triangle = new ArrayList<>();

        for(int i = 0; i < rows; i++) {
            List<Integer> row = new ArrayList<>();

            for(int j = 0; j <= i; j++) {
                row.add(sc.nextInt());
            }

            triangle.add(row);
        }

        int result = minimumTotal(triangle);
        System.out.println("The minimum total triangle is : " + result);
    }
}
