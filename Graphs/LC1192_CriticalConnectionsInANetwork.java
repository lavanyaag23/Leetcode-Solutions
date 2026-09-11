/*
 * LeetCode Problem #1192 - Critical Connections in a Network
 *
 * Difficulty: Hard
 * Topic: Graphs, DFS, Tarjan's Algorithm
 *
 * Problem Link:
 * https://leetcode.com/problems/critical-connections-in-a-network/
 *
 * Approach:
 * Use Tarjan's algorithm to find bridges in an undirected graph.
 *
 * For every node, store its discovery time and the lowest discovery
 * time reachable from its subtree.
 *
 * If low[next] > discovery[node], the edge between node and next
 * cannot be reached through any other path, so it is a critical
 * connection.
 *
 * Time Complexity: O(n + m)
 * Space Complexity: O(n + m)
 */

import java.util.*;

class Solution {

    private int time = 0;
    private List<List<Integer>> graph;
    private List<List<Integer>> result;
    private int[] discovery;
    private int[] low;

    public List<List<Integer>> criticalConnections(
            int n, List<List<Integer>> connections) {

        graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (List<Integer> edge : connections) {
            int u = edge.get(0);
            int v = edge.get(1);

            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        result = new ArrayList<>();
        discovery = new int[n];
        low = new int[n];

        Arrays.fill(discovery, -1);

        dfs(0, -1);

        return result;
    }

    private void dfs(int node, int parent) {

        discovery[node] = low[node] = time++;

        for (int next : graph.get(node)) {

            if (next == parent) {
                continue;
            }

            if (discovery[next] == -1) {

                dfs(next, node);

                low[node] = Math.min(low[node], low[next]);

                if (low[next] > discovery[node]) {
                    result.add(Arrays.asList(node, next));
                }

            } else {
                low[node] = Math.min(low[node], discovery[next]);
            }
        }
    }
}
