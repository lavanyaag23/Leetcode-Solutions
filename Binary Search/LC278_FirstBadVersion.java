/*
 * LeetCode Problem #278 - First Bad Version
 *
 * Difficulty: Easy
 * Topic: Binary Search
 *
 * Problem Link:
 * https://leetcode.com/problems/first-bad-version/
 *
 * Approach:
 * Use binary search to find the first bad version.
 *
 * If the middle version is bad, search the left half because
 * an earlier bad version may exist.
 *
 * If the middle version is good, search the right half.
 *
 * Continue until low and high point to the first bad version.
 *
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {

        int low = 1;
        int high = n;

        while (low < high) {

            int mid = low + (high - low) / 2;

            if (isBadVersion(mid)) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }
}
