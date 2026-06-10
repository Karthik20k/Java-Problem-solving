import java.util.*;
public class Samplearray{
       static Scanner s = new Scanner (System.in);
    public static void main(String[] args) {
        int n = s.nextInt();
        int arr [] = new int[n];
        for(int j=0;j<arr.length;j++){
            arr[j]=s.nextInt();
        }
        int b [] = new int[arr.length];

        System.arraycopy(arr, 0, b, 0, arr.length);

         System.out.print(Arrays.toString (b));
       
       
    
    }
}