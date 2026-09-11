/*
 * LeetCode Problem #2706 - Buy Two Chocolates
 *
 * Difficulty: Easy
 * Topic: Arrays, Sorting
 *
 * Problem Link:
 * https://leetcode.com/problems/buy-two-chocolates/
 *
 * Approach:
 * Find the two smallest prices in the array.
 *
 * If their total cost is greater than the available money, return
 * the original money. Otherwise, return the remaining money after
 * buying the two cheapest chocolates.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {
    public int buyChoco(int[] prices, int money) {

        int first = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;

        for (int price : prices) {

            if (price < first) {
                second = first;
                first = price;
            } else if (price < second) {
                second = price;
            }
        }

        int cost = first + second;

        if (cost > money) {
            return money;
        }

        return money - cost;
    }
}
