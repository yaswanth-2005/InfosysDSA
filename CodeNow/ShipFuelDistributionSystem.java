public class ShipFuelDistributionSystem {
    public static void main(String[] args) {
        int n = 5;
        int x = 12;
        int fuel[] = {1, 2, 3, 7, 5};

        int left = 0;
        int currSum = 0;

        for (int right = 0; right < n; right++) {
            currSum += fuel[right];

            while(currSum > x && left <= right) {
                currSum -= fuel[left];
                left++;
            }

            if (currSum == x) {
                System.out.println("YES");
                return;
            }
        }

        System.out.println("NO");
    }
}
