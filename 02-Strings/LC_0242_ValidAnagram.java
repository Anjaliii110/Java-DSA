/*
 * Problem: Valid Anagram (LeetCode #242)
 * Difficulty: Easy
 * Approach: Frequency array of size 26 to count character occurrences
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class LC_0242_ValidAnagram {

    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        int[] counts = new int[26];
        for (int i = 0; i < s.length(); i++) {
            counts[s.charAt(i) - 'a']++;
            counts[t.charAt(i) - 'a']--;
        }

        for (int count : counts) {
            if (count != 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        LC_0242_ValidAnagram solver = new LC_0242_ValidAnagram();
        System.out.println("Input: s = \"anagram\", t = \"nagaram\" -> Output: " + solver.isAnagram("anagram", "nagaram"));
        System.out.println("Input: s = \"rat\", t = \"car\" -> Output: " + solver.isAnagram("rat", "car"));
    }
}
