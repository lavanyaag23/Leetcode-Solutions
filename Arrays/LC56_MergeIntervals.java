/*
 * LeetCode Problem #56 - Merge Intervals
 *
 * Difficulty: Medium
 * Topic: Arrays, Sorting
 *
 * Problem Link:
 * https://leetcode.com/problems/merge-intervals/
 *
 * Approach:
 * Sort the intervals by their starting values.
 * Traverse the sorted intervals and compare each interval
 * with the last merged interval.
 * If they overlap, merge them by updating the ending value.
 * Otherwise, add the interval as a new merged interval.
 *
 * Time Complexity: O(n log n)
 * Space Complexity: O(n)
 */

import java.util.*;

class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> merged = new ArrayList<>();

        for (int[] interval : intervals) {
            if (merged.isEmpty() ||
                merged.get(merged.size() - 1)[1] < interval[0]) {

                merged.add(interval);
            } else {
                merged.get(merged.size() - 1)[1] =
                    Math.max(merged.get(merged.size() - 1)[1], interval[1]);
            }
        }

        return merged.toArray(new int[merged.size()][]);
    }
}
