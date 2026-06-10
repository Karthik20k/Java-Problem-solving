public class pair {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,7,8,9};
        int n = arr.length;

        // pair of 2
        // for(int i=0;i<n;i++){
        //     for(int j=1;j<n;j++){
        //         System.out.print("("+arr[i]+","+arr[j]+") ");
        //     }
        //     System.out.println(" ");
        // }

        //max pair
        int max = Integer.MIN_VALUE;
        for(int i =0;i<n;i++){
            int sum =0;
            for(int j=i+1;j<n;j++){
                System.out.print("("+arr[i]+","+arr[j]+") ");
                sum = arr[i]+arr[j];
                max = Math.max(max, sum);
            }
        }
        System.out.println("\n" + max);
    }
}
