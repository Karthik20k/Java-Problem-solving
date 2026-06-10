

public class sorted_and_rotated {

    public static boolean check(int[] nums) {
        int cnt = 0;

        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] > nums[i + 1]) {
                cnt++;
            }
        }

        if (cnt == 0) {
            return true;
        }

        if (cnt == 1 && nums[nums.length - 1] <= nums[0]) {
            return true;
        }

        return false;
    }


    public static void main(String[] args) {

        int[] arr = {2,1,3,4,5};

        boolean res = check(arr);

        System.out.println(res);
    }
}
