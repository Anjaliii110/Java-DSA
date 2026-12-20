/*
 * Problem: Binary Search (LeetCode #704)
 * Difficulty: Easy
 * Approach: Classic iterative binary search on sorted array
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 */

import java.util.Arrays;

public class LC_0704_BinarySearch {

    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            // Avoid integer overflow compared to (left + right) / 2
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                // Target must be in the right half
                left = mid + 1;
            } else {
                // Target must be in the left half
                right = mid - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        LC_0704_BinarySearch solver = new LC_0704_BinarySearch();
        int[] nums = { -1, 0, 3, 5, 9, 12 };
        System.out.println("Array: " + Arrays.toString(nums) + ", Target: 9 -> Index: " + solver.search(nums, 9));
        System.out.println("Array: " + Arrays.toString(nums) + ", Target: 2 -> Index: " + solver.search(nums, 2));
    }
}
