public class diamond1 {
    public static void main(String[] args) {
        int n =15;
         for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(i<=j -n/2|| i+j<=n-1 -n/2 || i>=j +n/2 || i+j>=n-1 +n/2||
                    // square
                    i==0|| j==0|| i==n-1||j==n-1 ) {
                    System.out.print("* ");
                    // System.out.print("  ");
                }
                else
                    System.out.print("  ");
                    // System.out.print("* ");
            
            }
            System.out.println();
           
        }
    }
    
}


