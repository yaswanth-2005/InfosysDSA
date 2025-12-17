import java.util.*;

public class MinimumProcessingTime2895 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> processorTime = new ArrayList<>(Arrays.asList(8, 10));
        List<Integer> tasks = new ArrayList<>(Arrays.asList(8, 7, 5, 4, 3, 2, 2, 1));
        int n = tasks.size();

        Collections.sort(processorTime);
        Collections.sort(tasks);

        int max = Integer.MIN_VALUE;

        for(int i = 0; i < processorTime.size(); i++){
            int process = processorTime.get(i);

            int taskTime = tasks.get(n - 1 - (i * 4));

            int currFinishingTime = process + taskTime;

            max = Math.max(max, currFinishingTime);
        }

        System.out.println(max);
    }
}
