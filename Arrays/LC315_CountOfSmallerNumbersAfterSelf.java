/*
 * LeetCode Problem #315 - Count of Smaller Numbers After Self
 *
 * Difficulty: Hard
 * Topic: Arrays, Merge Sort, Divide and Conquer
 *
 * Problem Link:
 * https://leetcode.com/problems/count-of-smaller-numbers-after-self/
 *
 * Approach:
 * Use Merge Sort with original indices.
 *
 * Maintain an array of indices representing the original positions.
 * During merging, count how many elements from the right half
 * are smaller than the current element from the left half.
 *
 * Add this count to the answer corresponding to the original index.
 *
 * Time Complexity: O(n log n)
 * Space Complexity: O(n)
 */

import java.util.*;

class Solution {

    private int[] indices;
    private int[] temp;
    private int[] counts;

    public List<Integer> countSmaller(int[] nums) {

        int n = nums.length;

        indices = new int[n];
        temp = new int[n];
        counts = new int[n];

        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }

        mergeSort(nums, 0, n - 1);

        List<Integer> result = new ArrayList<>();

        for (int count : counts) {
            result.add(count);
        }

        return result;
    }

    private void mergeSort(int[] nums, int left, int right) {

        if (left >= right) {
            return;
        }

        int mid = left + (right - left) / 2;

        mergeSort(nums, left, mid);
        mergeSort(nums, mid + 1, right);

        merge(nums, left, mid, right);
    }

    private void merge(int[] nums, int left, int mid, int right) {

        int i = left;
        int j = mid + 1;
        int k = left;
        int rightCount = 0;

        while (i <= mid && j <= right) {

            if (nums[indices[j]] < nums[indices[i]]) {

                temp[k++] = indices[j++];
                rightCount++;

            } else {

                counts[indices[i]] += rightCount;
                temp[k++] = indices[i++];
            }
        }

        while (i <= mid) {
            counts[indices[i]] += rightCount;
            temp[k++] = indices[i++];
        }

        while (j <= right) {
            temp[k++] = indices[j++];
        }

        for (int p = left; p <= right; p++) {
            indices[p] = temp[p];
        }
    }
}
