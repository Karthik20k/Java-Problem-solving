
import java.util.Arrays;

public class panagram {
    public static void main(String[] args) {
        
        String sentence =" the quick brown fox jumps over the lazy dog ";
        sentence = sentence.toLowerCase();
        boolean arr [] = new boolean[26];
        System.out.println(Arrays.toString(arr));
        System.out.println();
        for (int i = 0; i < sentence.length(); i++) {
            char ch = sentence.charAt(i);
            if (ch == ' ') continue;
            arr[ch-97] = true;
        }
        System.out.println(Arrays.toString(arr));
    }
}
