/*
 * Problem: Move Zeroes (LeetCode #283)
 * Difficulty: Easy
 * Approach: Two-pointer in-place swap
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

import java.util.Arrays;

public class LC_0283_MoveZeroes {

    public void moveZeroes(int[] nums) {
        int insertPos = 0;

        for (int num : nums) {
            if (num != 0) {
                nums[insertPos++] = num;
            }
        }

        while (insertPos < nums.length) {
            nums[insertPos++] = 0;
        }
    }

    public static void main(String[] args) {
        LC_0283_MoveZeroes solver = new LC_0283_MoveZeroes();
        int[] nums = { 0, 1, 0, 3, 12 };
        solver.moveZeroes(nums);
        System.out.println("After moving zeroes: " + Arrays.toString(nums));
    }
}
