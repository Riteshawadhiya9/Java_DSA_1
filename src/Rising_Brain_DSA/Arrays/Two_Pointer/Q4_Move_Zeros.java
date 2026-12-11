package Rising_Brain_DSA.Arrays.Two_Pointer;

import java.util.Arrays;

public class Q4_Move_Zeros {
    public static void main(String[] args) {
        int[] nums = new int[]{0, 1, 0, 3, 12};

        int[] ans = moveZeroes(nums);

        System.out.println(Arrays.toString(ans));

    }

    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    private static int[] moveZeroes(int[] nums) {
        int left = 0;
        int right = 0;

        while (right < nums.length) {
            if (nums[right] != 0) {
                swap(nums, left, right);
                left++;
            }
            right++;
        }
        return nums;
    }
    
}
