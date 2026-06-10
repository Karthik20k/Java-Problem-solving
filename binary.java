public class binary {
 
         public static int search(int arr[],int target){
             int i =0;
        int j =arr.length-1;
            while(i<=j){
                int mid = (i+j)/2;
                if(arr[mid]==target){
                    return mid;
                    
                }
                else if(arr[mid]>target){
                    j = mid-1;
                }
                else if(arr[mid]<target){
                    i = mid+1;
                }
                }
         return -1;
            }
    public static void main(String[] args) {
        int nums[] ={1,2,3,4,5,6};
        int key = 14;
        System.out.println("index of target is "+search(nums,key));
            }
    }

