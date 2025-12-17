
import java.util.*;

class EliminateMaxNoOfMonsters {

    public static void main(String args[]) {
        int dist[] = {1, 3, 4};
        int speed[] = {1, 1, 1};

        int[] arrival = new int[dist.length];
        int count = 0;

        for (int i = 0; i < dist.length; i++) {
            arrival[i] = dist[i] - 1 / speed[i];
        }

        Arrays.sort(arrival);
        
        for(int i = 0; i < dist.length; i++) {
            if(arrival[i] > i) 
                count++;
            else 
                break;
        }

        System.out.println(count);
    }
}
