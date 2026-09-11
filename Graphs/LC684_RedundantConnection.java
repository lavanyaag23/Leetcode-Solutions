/*
 * LeetCode Problem #684 - Redundant Connection
 *
 * Difficulty: Medium
 * Topic: Graphs, Union Find
 *
 * Problem Link:
 * https://leetcode.com/problems/redundant-connection/
 *
 * Approach:
 * Use the Disjoint Set Union (DSU) data structure.
 *
 * For every edge, check whether its two nodes already belong to
 * the same connected component. If they do, adding this edge would
 * create a cycle, so it is the redundant connection.
 *
 * Otherwise, merge the two components.
 *
 * Time Complexity: O(n * alpha(n))
 * Space Complexity: O(n)
 */

class Solution {

    private int[] parent;

    public int[] findRedundantConnection(int[][] edges) {

        int n = edges.length;

        parent = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            parent[i] = i;
        }

        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];

            if (find(u) == find(v)) {
                return edge;
            }

            union(u, v);
        }

        return new int[0];
    }

    private int find(int node) {

        if (parent[node] != node) {
            parent[node] = find(parent[node]);
        }

        return parent[node];
    }

    private void union(int u, int v) {

        int parentU = find(u);
        int parentV = find(v);

        parent[parentU] = parentV;
    }
}
