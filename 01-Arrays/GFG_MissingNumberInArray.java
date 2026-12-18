/*
 * Problem: Missing Number in Array (GeeksforGeeks)
 * Difficulty: Easy
 * Approach: Arithmetic sum formula for 1..n
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class GFG_MissingNumberInArray {

    public int missingNumber(int[] arr, int n) {
        long expectedSum = (long) n * (n + 1) / 2;
        long actualSum = 0;

        for (int num : arr) {
            actualSum += num;
        }

        return (int) (expectedSum - actualSum);
    }

    public static void main(String[] args) {
        GFG_MissingNumberInArray solver = new GFG_MissingNumberInArray();
        int[] arr = { 1, 2, 3, 5 };
        System.out.println("Missing Number: " + solver.missingNumber(arr, 5));
    }
}
