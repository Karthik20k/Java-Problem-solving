public class Arrayproblem {
    public static void main(String[] args) {
        int arr[] = {-7,1,5,2,-4,3,0};
        int sum =0;
        for(int num : arr){
            sum += num;
        }
        int left = 0;
        int right = sum;

        for (int i =0;i<arr.length;i++) {
            left +=arr[i];
            if(left == right){
                System.out.println(arr[i]);
                break;
            }
            right-=arr[i];
            
        }
    }
}
