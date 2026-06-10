import java.util.Arrays;

public class rightshift_by_k {
    public static void main(String[] args) {
          int a [] ={1,2,3,4,5,6};
          int n = a.length;
          int b [] = new int[n];
          int  k = 4;
          for(int i =0 ;i<n;i++){
            b[(i+k)%n] = a[i];
          }

          System.out.println(Arrays.toString(b));
    }
    
}
