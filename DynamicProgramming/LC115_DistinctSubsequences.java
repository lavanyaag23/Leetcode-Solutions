/*
 * LeetCode Problem #115 - Distinct Subsequences
 *
 * Difficulty: Hard
 * Topic: Dynamic Programming, String
 *
 * Problem Link:
 * https://leetcode.com/problems/distinct-subsequences/
 *
 * Approach:
 * Use dynamic programming where dp[j] represents the number of ways
 * to form the first j characters of t using the characters processed
 * from s.
 *
 * If the current characters match, we can either use the current
 * character or skip it.
 *
 * Update the array from right to left so that previous values are
 * not overwritten before they are used.
 *
 * Time Complexity: O(m * n)
 * Space Complexity: O(n)
 */

class Solution {
    public int numDistinct(String s, String t) {

        int m = s.length();
        int n = t.length();

        int[] dp = new int[n + 1];
        dp[0] = 1;

        for (int i = 1; i <= m; i++) {

            for (int j = n; j >= 1; j--) {

                if (s.charAt(i - 1) == t.charAt(j - 1)) {
                    dp[j] += dp[j - 1];
                }
            }
        }

        return dp[n];
    }
}
