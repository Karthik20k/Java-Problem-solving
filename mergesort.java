
import java.util.Arrays;



public class mergesort {
    public static void main(String[] args) {
         int a [] = {5,4,3,2,1}, n = a.length;
         int b [] = {6,7,8,9,10},m = b.length;
         int merged [] = new int [n+m];
         int k =0;
         for(int i = 0 ; i<n ;i++ ){
            merged[k]=a[i];
            k++;
         }
         System.out.println(k);
         for(int i = 0 ; i<n ;i++ ){
            merged[k]=b[i];
            k++;
         }
         System.out.println(k);

            for(int i = 0 ; i<merged.length ;i++ ){
              System.out.print(merged[i]+" ");
            }
            Arrays.sort(merged);
            System.err.println("\n" + Arrays.toString(merged));
    }
}
