
import java.util.*;

class SubarrayWithSumEqualsK {

    public static void main(String args[]) {
        int arr[] = {1, 1, 1};
        int k = 2;

        Map<Integer, Integer> freq = new HashMap<>();

        int count = 0, prefSum = 0;
        freq.put(0, 1);

        for (int i = 0; i < arr.length; i++) {
            prefSum += arr[i];

            if (freq.containsKey(prefSum - k)) {
                count += freq.get(prefSum - k);
            }

            freq.put(prefSum, freq.getOrDefault(prefSum, 0) + 1);
        }

        System.out.println(count);
    }
}
