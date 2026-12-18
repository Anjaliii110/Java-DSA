/*
 * Problem: Maximum Subarray (LeetCode #53)
 * Difficulty: Medium
 * Approach: Kadane's Algorithm
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class LC_0053_MaximumSubarray {

    public int maxSubArray(int[] nums) {
        int currentSum = nums[0];
        int maxSum = nums[0];

        for (int i = 1; i < nums.length; i++) {
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            maxSum = Math.max(maxSum, currentSum);
        }

        return maxSum;
    }

    public static void main(String[] args) {
        LC_0053_MaximumSubarray solver = new LC_0053_MaximumSubarray();
        int[] nums = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };
        System.out.println("Max Subarray Sum: " + solver.maxSubArray(nums));
    }
}
