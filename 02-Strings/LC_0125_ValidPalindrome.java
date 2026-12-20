/*
 * Problem: Valid Palindrome (LeetCode #125)
 * Difficulty: Easy
 * Approach: Two pointers skipping non-alphanumeric characters
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class LC_0125_ValidPalindrome {

    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            // Skip non-alphanumeric characters from the left
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }
            // Skip non-alphanumeric characters from the right
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }

            // Compare characters case-insensitively
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    public static void main(String[] args) {
        LC_0125_ValidPalindrome solver = new LC_0125_ValidPalindrome();
        String s1 = "A man, a plan, a canal: Panama";
        String s2 = "race a car";
        System.out.println("\"" + s1 + "\" -> " + solver.isPalindrome(s1));
        System.out.println("\"" + s2 + "\" -> " + solver.isPalindrome(s2));
    }
}
