/*
 * LeetCode Problem #2053 - Kth Distinct String in an Array
 *
 * Difficulty: Easy
 * Topic: Arrays, Strings, HashMap
 *
 * Problem Link:
 * https://leetcode.com/problems/kth-distinct-string-in-an-array/
 *
 * Approach:
 * Count the frequency of each string using a HashMap.
 *
 * Traverse the array in its original order. If a string appears
 * exactly once, decrease k.
 *
 * When k becomes 0, return that string.
 *
 * If fewer than k distinct strings exist, return an empty string.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

import java.util.*;

class Solution {
    public String kthDistinct(String[] arr, int k) {

        HashMap<String, Integer> frequency = new HashMap<>();

        for (String str : arr) {
            frequency.put(str, frequency.getOrDefault(str, 0) + 1);
        }

        for (String str : arr) {

            if (frequency.get(str) == 1) {
                k--;

                if (k == 0) {
                    return str;
                }
            }
        }

        return "";
    }
}
