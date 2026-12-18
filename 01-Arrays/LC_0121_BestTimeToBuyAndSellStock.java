/*
 * Problem: Best Time to Buy and Sell Stock (LeetCode #121)
 * Difficulty: Easy
 * Approach: Single-pass minimum price tracking
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class LC_0121_BestTimeToBuyAndSellStock {

    public int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int price : prices) {
            if (price < minPrice) {
                minPrice = price;
            } else {
                maxProfit = Math.max(maxProfit, price - minPrice);
            }
        }

        return maxProfit;
    }

    public static void main(String[] args) {
        LC_0121_BestTimeToBuyAndSellStock solver = new LC_0121_BestTimeToBuyAndSellStock();
        int[] prices = { 7, 1, 5, 3, 6, 4 };
        System.out.println("Max Profit: " + solver.maxProfit(prices));
    }
}
