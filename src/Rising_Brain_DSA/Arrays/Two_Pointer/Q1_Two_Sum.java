package Rising_Brain_DSA.Arrays.Two_Pointer;

import java.util.Arrays;

public class Q1_Two_Sum {

    // Approach 1: Brute Force
    // Time: O(n²) | Space: O(1)
    public static int[] bruteForce(int[] arr, int target) {

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] + arr[j] == target) {
                    return new int[]{i, j};
                }
            }
        }

        return new int[]{-1, -1};
    }

    // Approach 2: Two Pointers (Sorted Array)
    // Time: O(n) | Space: O(1)
    public static int[] optimal(int[] arr, int target) {

        int i = 0;
        int j = arr.length - 1;

        while (i < j) {

            int sum = arr[i] + arr[j];

            if (sum == target) {
                return new int[]{i, j};
            } else if (sum < target) {
                i++;
            } else {
                j--;
            }
        }

        return new int[]{-1, -1};
    }

    // Driver Code
    public static void main(String[] args) {

        int[] arr = {0, 2, 3, 4, 4, 6};
        int target = 12;

        int[] bruteAns = bruteForce(arr, target);
        int[] optimalAns = optimal(arr, target);

        System.out.println("Brute Force: " + Arrays.toString(bruteAns));

        System.out.println("Optimal: " + Arrays.toString(optimalAns));
    }
}