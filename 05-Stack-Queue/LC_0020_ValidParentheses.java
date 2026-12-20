/*
 * Problem: Valid Parentheses (LeetCode #20)
 * Difficulty: Easy
 * Approach: Stack (ArrayDeque) to match opening and closing brackets
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

import java.util.ArrayDeque;
import java.util.Deque;

public class LC_0020_ValidParentheses {

    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        for (char c : s.toCharArray()) {
            if (c == '(') {
                stack.push(')');
            } else if (c == '{') {
                stack.push('}');
            } else if (c == '[') {
                stack.push(']');
            } else if (stack.isEmpty() || stack.pop() != c) {
                return false;
            }
        }

        return stack.isEmpty();
    }

    public static void main(String[] args) {
        LC_0020_ValidParentheses solver = new LC_0020_ValidParentheses();
        System.out.println("Input: \"()\" -> Output: " + solver.isValid("()"));
        System.out.println("Input: \"()[]{}\" -> Output: " + solver.isValid("()[]{}"));
        System.out.println("Input: \"(]\" -> Output: " + solver.isValid("(]"));
    }
}
