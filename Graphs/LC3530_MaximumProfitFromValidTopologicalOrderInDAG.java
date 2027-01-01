/*
 * LeetCode Problem #3530 - Maximum Profit from Valid Topological Order in DAG
 *
 * Difficulty: Hard
 * Topic: Graphs, Dynamic Programming, Bitmask, Topological Sort
 *
 * Problem Link:
 * https://leetcode.com/problems/maximum-profit-from-valid-topological-order-in-dag/
 *
 * Approach:
 * Use Bitmask Dynamic Programming.
 *
 * Each bit in the mask represents whether a node has already
 * been processed.
 *
 * dp[mask] stores the maximum profit possible after processing
 * the nodes represented by that mask.
 *
 * A node can be selected only when all its prerequisite nodes
 * have already been processed.
 *
 * The position of the next node is the number of processed
 * nodes plus one. Update the DP state with the maximum profit.
 *
 * Time Complexity: O(n * 2^n)
 * Space Complexity: O(2^n)
 */

import java.util.*;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int[] prerequisites = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            prerequisites[v] |= (1 << u);
        }

        int totalMasks = 1 << n;

        int[] dp = new int[totalMasks];
        Arrays.fill(dp, -1);

        dp[0] = 0;

        for (int mask = 0; mask < totalMasks; mask++) {

            if (dp[mask] == -1) {
                continue;
            }

            int position = Integer.bitCount(mask) + 1;

            for (int node = 0; node < n; node++) {

                int bit = 1 << node;

                if ((mask & bit) != 0) {
                    continue;
                }

                if ((mask & prerequisites[node]) != prerequisites[node]) {
                    continue;
                }

                int newMask = mask | bit;

                int profit = dp[mask] + position * score[node];

                dp[newMask] = Math.max(dp[newMask], profit);
            }
        }

        return dp[totalMasks - 1];
    }
}
