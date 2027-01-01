/*
 * LeetCode Problem #26 - Remove Duplicates from Sorted Array
 *
 * Difficulty: Easy
 * Topic: Arrays, Two Pointers
 *
 * Problem Link:
 * https://leetcode.com/problems/remove-duplicates-from-sorted-array/
 *
 * Approach:
 * Use two pointers to remove duplicates in-place.
 * The first pointer tracks the position of the last unique element.
 * The second pointer traverses the array.
 * Whenever a new unique element is found, place it
 * immediately after the previous unique element.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {
    public int removeDuplicates(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }

        int k = 1;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[k - 1]) {
                nums[k] = nums[i];
                k++;
            }
        }

        return k;
    }
}
