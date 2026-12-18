/*
 * Problem: Two Sum (LeetCode #1)
 * Difficulty: Easy
 * Approach: HashMap for O(1) complement lookup
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class LC_0001_TwoSum {

    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (seen.containsKey(complement)) {
                return new int[] { seen.get(complement), i };
            }
            seen.put(nums[i], i);
        }

        throw new IllegalArgumentException("No two sum solution found");
    }

    public static void main(String[] args) {
        LC_0001_TwoSum solver = new LC_0001_TwoSum();
        int[] nums = { 2, 7, 11, 15 };
        int target = 9;
        System.out.println("Output: " + Arrays.toString(solver.twoSum(nums, target)));
    }
}
