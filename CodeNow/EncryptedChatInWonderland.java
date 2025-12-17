public class EncryptedChatInWonderland {
    public static void main(String[] args) {
        String s = "abcdefghi";
        int k = 3;

//        // It's almost correct but it fails if the length of string is not a multiple of k then the code crashes so
//        StringBuilder res = new StringBuilder();
//
//        for(int i = 0; i < s.length(); i+=k) {
//            StringBuilder temp = new StringBuilder(s.substring(i, i+k));
//            temp.reverse();
//            res.append(temp);
//        }
//
//        System.out.println(res.toString());

        char[] arr = s.toCharArray();
        for(int i = 0; i < arr.length; i+=k){
            int left = i;
            int right = Math.min(i + k - 1, arr.length - 1);

            while(left < right){
                char temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            }
        }

        System.out.println(new String(arr));
    }
}
