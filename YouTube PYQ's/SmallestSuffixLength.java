import java.util.*;
public class SmallestSuffixLength {
    public static void main(String[] args) {
        String s = "mzadpoghykhnt";
        String query = "yk";

        List<String> suffixes = new ArrayList<String>();
        int totalLength = 0;

        for(int i = 0; i < s.length(); i++){
            suffixes.add(s.substring(i));
        }

        Collections.sort(suffixes);

        for(String suffix : suffixes){
            if(suffix.startsWith(query)) {
                totalLength += suffix.length();
                break;
            }
        }

        System.out.println(totalLength);
    }
}
