public class WineSelling {
    public static void main(String[] args) {
        int[] arr = {5, -4, 1, -3, 1};
        int minus = 0;
        int plus = 0;
        int operations = 0;
        int n = arr.length;

        while(plus < n && minus < n) {
            while(plus < n && arr[plus] <= 0) {
                plus++;
            }

            while(minus < n && arr[minus] >= 0) {
                minus++;
            }

            if(minus < n && plus < n) {
                if(Math.abs(arr[plus]) >= Math.abs(arr[minus])) {
                    operations += Math.abs(plus - minus) * Math.abs(arr[minus]);
                    arr[plus] += arr[minus];
                    arr[minus] = 0;
                } else {
                    operations += Math.abs(plus - minus) * Math.abs(arr[plus]);
                    arr[minus] += arr[plus];
                    arr[plus] = 0;
                }
            }
        }

        System.out.println(operations);
    }
}
