/*
 * LeetCode Problem #226 - Invert Binary Tree
 *
 * Difficulty: Easy
 * Topic: Trees, Recursion, DFS
 *
 * Problem Link:
 * https://leetcode.com/problems/invert-binary-tree/
 *
 * Approach:
 * Recursively visit each node and swap its left and right children.
 *
 * The same process is applied to both subtrees until reaching null
 * nodes.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(h), where h is the height of the tree
 */

class Solution {
    public TreeNode invertTree(TreeNode root) {

        if (root == null) {
            return null;
        }

        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;

        invertTree(root.left);
        invertTree(root.right);

        return root;
    }
}
