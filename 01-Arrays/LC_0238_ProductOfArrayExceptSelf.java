/*
 * Problem: Product of Array Except Self (LeetCode #238)
 * Difficulty: Medium
 * Approach: Prefix and Suffix products computed in two passes using the output array
 * Time Complexity: O(n)
 * Space Complexity: O(1) extra space (excluding output array)
 */

import java.util.Arrays;

public class LC_0238_ProductOfArrayExceptSelf {

    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];

        result[0] = 1;
        for (int i = 1; i < n; i++) {
            result[i] = result[i - 1] * nums[i - 1];
        }

        int suffix = 1;
        for (int i = n - 1; i >= 0; i--) {
            result[i] *= suffix;
            suffix *= nums[i];
        }

        return result;
    }

    public static void main(String[] args) {
        LC_0238_ProductOfArrayExceptSelf solver = new LC_0238_ProductOfArrayExceptSelf();
        int[] nums1 = { 1, 2, 3, 4 };
        int[] nums2 = { -1, 1, 0, -3, 3 };
        System.out.println("Input: " + Arrays.toString(nums1) + " -> Output: " + Arrays.toString(solver.productExceptSelf(nums1)));
        System.out.println("Input: " + Arrays.toString(nums2) + " -> Output: " + Arrays.toString(solver.productExceptSelf(nums2)));
    }
}
