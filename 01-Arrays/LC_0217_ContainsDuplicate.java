/*
 * Problem: Contains Duplicate (LeetCode #217)
 * Difficulty: Easy
 * Approach: HashSet to track seen elements in O(1) average time
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class LC_0217_ContainsDuplicate {

    public boolean containsDuplicate(int[] nums) {
        // Store previously visited numbers for fast duplicate lookup
        Set<Integer> seen = new HashSet<>();

        for (int num : nums) {
            // If add() returns false, the element is already in the set
            if (!seen.add(num)) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        LC_0217_ContainsDuplicate solver = new LC_0217_ContainsDuplicate();
        int[] nums1 = { 1, 2, 3, 1 };
        int[] nums2 = { 1, 2, 3, 4 };
        System.out.println("Input: " + Arrays.toString(nums1) + " -> Output: " + solver.containsDuplicate(nums1));
        System.out.println("Input: " + Arrays.toString(nums2) + " -> Output: " + solver.containsDuplicate(nums2));
    }
}
