public class AverageWaitingTime1701 {
    public static void main(String[] args) {
        int[][] customers = {{5, 2}, {5, 4}, {10, 3}, {20, 1}};

        int avail = 0;
        double totalTime = 0;

        for(int[] cust : customers) {
            int arrivalTime = cust[0];
            int timeTaken = cust[1];

            avail = Math.max(avail, arrivalTime) + timeTaken;
            totalTime += avail - arrivalTime;
        }

        System.out.println(totalTime / customers.length);
    }
}
