/*
 * LeetCode Problem #1111 - Maximum Nesting Depth of Two Valid Parentheses Strings
 *
 * Difficulty: Medium
 * Topic: String, Greedy
 *
 * Problem Link:
 * https://leetcode.com/problems/maximum-nesting-depth-of-two-valid-parentheses-strings/
 *
 * Approach:
 * Assign each pair of parentheses to one of two groups.
 * Use the current nesting depth to alternate assignments.
 * Assign parentheses at even and odd depths to different groups.
 * This balances the maximum nesting depth between both groups.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1) auxiliary space
 */

class Solution {
    public int[] maxDepthAfterSplit(String seq) {
        int n = seq.length();
        int[] result = new int[n];

        int depth = 0;

        for (int i = 0; i < n; i++) {
            if (seq.charAt(i) == '(') {
                depth++;
                result[i] = depth % 2;
            } else {
                result[i] = depth % 2;
                depth--;
            }
        }

        return result;
    }
}
