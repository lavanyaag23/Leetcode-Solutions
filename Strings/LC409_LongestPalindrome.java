/*
 * LeetCode Problem #409 - Longest Palindrome
 *
 * Difficulty: Easy
 * Topic: Strings, Hash Table, Greedy
 *
 * Problem Link:
 * https://leetcode.com/problems/longest-palindrome/
 *
 * Approach:
 * Count the frequency of every character.
 *
 * For each character, use the largest even count because palindrome
 * characters can be placed symmetrically on both sides.
 *
 * If there is any character with an odd count, one such character
 * can be placed in the center of the palindrome.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {
    public int longestPalindrome(String s) {

        int[] count = new int[128];

        for (char ch : s.toCharArray()) {
            count[ch]++;
        }

        int length = 0;
        boolean hasOdd = false;

        for (int value : count) {

            length += (value / 2) * 2;

            if (value % 2 == 1) {
                hasOdd = true;
            }
        }

        if (hasOdd) {
            length++;
        }

        return length;
    }
}
