package Rising_Brain_DSA.Arrays.Two_Pointer;

import java.util.Arrays;

public class Q3_Sort_Colors {

    // Swap two elements
    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    // Optimal Approach: Dutch National Flag Algorithm
    // Time: O(n) | Space: O(1)
    private static int[] sortColors(int[] nums) {

        int low = 0;
        int mid = 0;
        int high = nums.length - 1;

        while (mid <= high) {

            if (nums[mid] == 0) {
                swap(nums, mid, low);
                low++;
                mid++;

            } else if (nums[mid] == 1) {
                mid++;

            } else {
                swap(nums, mid, high);
                high--;
            }
        }

        return nums;
    }

    public static void main(String[] args) {

        int[] arr = {2, 0, 2, 1, 1, 0};

        int[] ans = sortColors(arr);

        System.out.println(Arrays.toString(ans));
    }
}