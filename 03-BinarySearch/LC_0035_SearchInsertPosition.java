/*
 * Problem: Search Insert Position (LeetCode #35)
 * Difficulty: Easy
 * Approach: Binary Search to find the target or its sorted insertion index
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 */

import java.util.Arrays;

public class LC_0035_SearchInsertPosition {

    public int searchInsert(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return left;
    }

    public static void main(String[] args) {
        LC_0035_SearchInsertPosition solver = new LC_0035_SearchInsertPosition();
        int[] nums = { 1, 3, 5, 6 };
        System.out.println("Input: " + Arrays.toString(nums) + ", target = 5 -> Output: " + solver.searchInsert(nums, 5));
        System.out.println("Input: " + Arrays.toString(nums) + ", target = 2 -> Output: " + solver.searchInsert(nums, 2));
        System.out.println("Input: " + Arrays.toString(nums) + ", target = 7 -> Output: " + solver.searchInsert(nums, 7));
    }
}
