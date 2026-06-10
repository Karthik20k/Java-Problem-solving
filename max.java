public class max {
    public static void main(String[] args) {
        int ar[] = {10,20,30,40,50,50};
        int max = ar[0];
        int smax = 0;

        for (int i = 1; i < ar.length; i++) {
             if(ar[i]>max){
               smax= max;
               max =ar[i];
             }
        }
        System.out.println(smax);
    }
}
