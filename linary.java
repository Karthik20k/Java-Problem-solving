public class linary {
    public static int search(int arr[],int target){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int []nums={1,2,3,4,5,6};
        int key = 0;
        System.out.println("index of target is "+search(nums,key));
    }
    }

