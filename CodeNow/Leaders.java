import java.util.*;

public class Leaders {
    public static void main(String[] args) {
        int[] arr = {16, 17, 4, 1, 3, 5, 2};
        List<Integer> list = new ArrayList<>();

        int currMax = arr[arr.length - 1];
        list.add(currMax);

        for(int i = arr.length - 2; i >= 0; i--) {
            if(arr[i] > currMax) {
                currMax = arr[i];
                list.add(currMax);
            }
        }

        for(int i = list.size() - 1; i >= 0; i--) {
            System.out.print(list.get(i) + " ");
        }
    }
}
