/*
 * Problem: Majority Element (LeetCode #169)
 * Difficulty: Easy
 * Approach: Boyer-Moore Voting Algorithm to find the majority element in linear time
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

import java.util.Arrays;

public class LC_0169_MajorityElement {

    public int majorityElement(int[] nums) {
        int candidate = 0;
        int count = 0;

        for (int num : nums) {
            if (count == 0) {
                candidate = num;
            }
            count += (num == candidate) ? 1 : -1;
        }

        return candidate;
    }

    public static void main(String[] args) {
        LC_0169_MajorityElement solver = new LC_0169_MajorityElement();
        int[] nums1 = { 3, 2, 3 };
        int[] nums2 = { 2, 2, 1, 1, 1, 2, 2 };
        System.out.println("Input: " + Arrays.toString(nums1) + " -> Output: " + solver.majorityElement(nums1));
        System.out.println("Input: " + Arrays.toString(nums2) + " -> Output: " + solver.majorityElement(nums2));
    }
}
