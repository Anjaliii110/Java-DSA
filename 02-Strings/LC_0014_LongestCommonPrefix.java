/*
 * Problem: Longest Common Prefix (LeetCode #14)
 * Difficulty: Easy
 * Approach: Horizontal scanning across strings to shrink the prefix
 * Time Complexity: O(S) where S is the sum of all characters in all strings
 * Space Complexity: O(1)
 */

import java.util.Arrays;

public class LC_0014_LongestCommonPrefix {

    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) {
            return "";
        }

        String prefix = strs[0];
        for (int i = 1; i < strs.length; i++) {
            while (!strs[i].startsWith(prefix)) {
                prefix = prefix.substring(0, prefix.length() - 1);
                if (prefix.isEmpty()) {
                    return "";
                }
            }
        }

        return prefix;
    }

    public static void main(String[] args) {
        LC_0014_LongestCommonPrefix solver = new LC_0014_LongestCommonPrefix();
        String[] strs1 = { "flower", "flow", "flight" };
        String[] strs2 = { "dog", "racecar", "car" };
        System.out.println("Input: " + Arrays.toString(strs1) + " -> Output: \"" + solver.longestCommonPrefix(strs1) + "\"");
        System.out.println("Input: " + Arrays.toString(strs2) + " -> Output: \"" + solver.longestCommonPrefix(strs2) + "\"");
    }
}
