import java.util.Scanner;

public class RemoveElementsByPair {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        if (s.length() == 1) {
            System.out.println(1);
            return;
        }
        String[] split = s.replace(" ", "").split("");
        int[] arr = new int[split.length];
        for (int i = 0; i < split.length; i++) {
            arr[i] = Integer.parseInt(split[i]);
        }

        int count = 0;
        boolean[] visited = new boolean[arr.length];

        for (int i = 0; i < arr.length; i++) {
            if (visited[i]) {
                continue;
            }

            int j = i + 1;

            while (j < arr.length && (visited[j] || arr[j] == arr[i])) {
                j++;
            }

            if (j < arr.length) {
                visited[j] = true;
                visited[i] = true;
                count++;
            } else {
                visited[i] = true;
                count++;
            }

        }

//        for (int n : arr) {
//            System.out.print(n + " ");
//        }

        System.out.println(count);


//        public static void main(String[] args) {
//            Scanner sc = new Scanner(System.in);
//            int n = sc.nextInt(); // [24]
//            List<Integer> a = new ArrayList<>(); // [24]
//
//            for(int i = 0; i < n; i++) {
//                a.add(sc.nextInt()); // [25]
//            }
//
//            Collections.sort(a); // [25]
//            int ans = 0;
//
//            while(!a.isEmpty()) { // [25]
//                if(a.size() > 1 && !a.get(0).equals(a.get(a.size() - 1))) { // [25]
//                    a.remove(a.size() - 1); // Pop last [26]
//                    if(!a.isEmpty()) {
//                        a.remove(0); // Pop first [26]
//                    }
//                    ans++; // [26]
//                } else {
//                    a.remove(0); // Ends equal, remove one [26]
//                    ans++; // [26]
//                }
//            }
//            System.out.println(ans); // [27]

    }
}
