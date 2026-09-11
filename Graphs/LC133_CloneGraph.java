/*
 * LeetCode Problem #133 - Clone Graph
 *
 * Difficulty: Medium
 * Topic: Graphs, BFS, HashMap
 *
 * Problem Link:
 * https://leetcode.com/problems/clone-graph/
 *
 * Approach:
 * Use BFS to traverse the original graph and create a copy of
 * every node.
 *
 * A HashMap stores the mapping between each original node and its
 * cloned node. This prevents creating duplicate copies and also
 * handles cycles in the graph.
 *
 * Time Complexity: O(n + e)
 * Space Complexity: O(n)
 */

import java.util.*;

class Solution {
    public Node cloneGraph(Node node) {

        if (node == null) {
            return null;
        }

        Map<Node, Node> map = new HashMap<>();
        Queue<Node> queue = new LinkedList<>();

        map.put(node, new Node(node.val));
        queue.offer(node);

        while (!queue.isEmpty()) {

            Node current = queue.poll();

            for (Node neighbor : current.neighbors) {

                if (!map.containsKey(neighbor)) {
                    map.put(neighbor, new Node(neighbor.val));
                    queue.offer(neighbor);
                }

                map.get(current).neighbors.add(map.get(neighbor));
            }
        }

        return map.get(node);
    }
}
