/*
 * Problem: Search in Rotated Sorted Array (LeetCode #33)
 * Difficulty: Medium
 * Approach: Modified Binary Search checking which half is sorted at each step
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 */

import java.util.Arrays;

public class LC_0033_SearchInRotatedSortedArray {

    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return mid;
            }

            if (nums[left] <= nums[mid]) {
                if (target >= nums[left] && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else {
                if (target > nums[mid] && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        LC_0033_SearchInRotatedSortedArray solver = new LC_0033_SearchInRotatedSortedArray();
        int[] nums = { 4, 5, 6, 7, 0, 1, 2 };
        System.out.println("Input: " + Arrays.toString(nums) + ", target = 0 -> Output: " + solver.search(nums, 0));
        System.out.println("Input: " + Arrays.toString(nums) + ", target = 3 -> Output: " + solver.search(nums, 3));
    }
}
