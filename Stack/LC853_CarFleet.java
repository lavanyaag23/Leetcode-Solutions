/*
 * LeetCode Problem #853 - Car Fleet
 *
 * Difficulty: Medium
 * Topic: Array, Sorting, Stack, Greedy
 *
 * Problem Link:
 * https://leetcode.com/problems/car-fleet/
 *
 * Approach:
 * Sort cars by their starting positions.
 * Calculate the time each car takes to reach the target.
 * Traverse cars from the closest to the target to the farthest.
 * If a car takes longer than the fleet ahead, it forms a new fleet.
 * Otherwise, it joins the fleet ahead.
 *
 * Time Complexity: O(n log n)
 * Space Complexity: O(n)
 */

import java.util.*;

class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;

        int[][] cars = new int[n][2];

        for (int i = 0; i < n; i++) {
            cars[i][0] = position[i];
            cars[i][1] = speed[i];
        }

        Arrays.sort(cars, (a, b) -> Integer.compare(b[0], a[0]));

        int fleets = 0;
        double lastTime = 0.0;

        for (int[] car : cars) {
            double time = (double) (target - car[0]) / car[1];

            if (time > lastTime) {
                fleets++;
                lastTime = time;
            }
        }

        return fleets;
    }
}
