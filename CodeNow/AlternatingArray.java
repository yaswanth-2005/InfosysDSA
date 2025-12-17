//import java.util.*;
//
//class AlternatingArray {
//    public static void main(String[] args) {
//        int n = 5;
//        int arr[] = {1, 2, 3, 4, 5};
//
//        int patternA = 0;
//        int patternB = 0;
//
//        for (int i = 0; i < n; i++) {
//            int num = arr[i];
//            int parity = num % 2;
//
//            if (i % 2 != parity) patternA++;
//
//            if (i % 2 == parity) patternB++;
//        }
//
//        System.out.println(patternA);
//        System.out.println(patternB);
//    }
//}
//


import java.util.*;

class AlternatingArray {
    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5};
        int n = 5;

        int pattern1 = 0;

        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) {
                if (arr[i] % 2 != 0)
                    pattern1++;
            } else {
                if (arr[i] % 2 == 0)
                    pattern1++;
            }
        }

        int pattern2 = 0;
        for (int i = 0; i < n; i++) {
            if(i % 2 == 0) {
                if(arr[i] % 2 == 0)
                    pattern2++;
            } else {
                if(arr[i] % 2 != 0)
                    pattern2++;
            }
        }

        System.out.println(pattern1);
        System.out.println(pattern2);
    }
}