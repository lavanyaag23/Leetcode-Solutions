/*
 * LeetCode Problem #164 - Maximum Gap
 *
 * Difficulty: Medium
 * Topic: Arrays, Sorting, Bucket Sort
 *
 * Problem Link:
 * https://leetcode.com/problems/maximum-gap/
 *
 * Approach:
 * Use Bucket Sort to achieve linear time complexity.
 * Calculate the minimum bucket size using the range of values.
 * Place each number into its corresponding bucket.
 * Track the minimum and maximum value in every bucket.
 * The maximum gap will be found between consecutive non-empty buckets.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

class Solution {
    public int maximumGap(int[] nums) {
        int n = nums.length;

        if (n < 2) {
            return 0;
        }

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for (int num : nums) {
            min = Math.min(min, num);
            max = Math.max(max, num);
        }

        if (min == max) {
            return 0;
        }

        int bucketSize = Math.max(1, (max - min) / (n - 1));
        int bucketCount = (max - min) / bucketSize + 1;

        int[] bucketMin = new int[bucketCount];
        int[] bucketMax = new int[bucketCount];
        boolean[] used = new boolean[bucketCount];

        for (int num : nums) {
            int index = (num - min) / bucketSize;

            bucketMin[index] = used[index]
                    ? Math.min(bucketMin[index], num) : num;

            bucketMax[index] = used[index]
                    ? Math.max(bucketMax[index], num) : num;

            used[index] = true;
        }

        int maxGap = 0;
        int previousMax = min;

        for (int i = 0; i < bucketCount; i++) {
            if (!used[i]) {
                continue;
            }

            maxGap = Math.max(maxGap, bucketMin[i] - previousMax);
            previousMax = bucketMax[i];
        }

        return maxGap;
    }
}
