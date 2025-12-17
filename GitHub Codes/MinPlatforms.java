public class MinPlatforms {
    public static void main(String[] args) {
        int[] arr = {900, 940, 950, 1100, 1500, 1800};
        int[] dep = {910, 1200, 1120, 1130, 1900, 2000};

        int i = 0, j = 0, platforms = 0, maxPlatforms = 0;

        while(i < arr.length && j < arr.length) {
            if(arr[i] <= dep[j]) {
                platforms++;
                maxPlatforms = Math.max(maxPlatforms, platforms);
                i++;
            } else {
                platforms--;
                j++;
            }
        }

        System.out.println(maxPlatforms);
    }
}
