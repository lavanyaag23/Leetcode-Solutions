/*
 * LeetCode Problem #605 - Can Place Flowers
 *
 * Difficulty: Easy
 * Topic: Arrays, Greedy
 *
 * Problem Link:
 * https://leetcode.com/problems/can-place-flowers/
 *
 * Approach:
 * Traverse the flowerbed and check whether a flower can be planted
 * at the current position.
 *
 * A flower can be planted when the current position is empty and
 * both adjacent positions are also empty or outside the array.
 *
 * Plant the flower whenever possible and decrease n.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {

        for (int i = 0; i < flowerbed.length && n > 0; i++) {

            if (flowerbed[i] == 0) {

                boolean leftEmpty = (i == 0 || flowerbed[i - 1] == 0);
                boolean rightEmpty = (i == flowerbed.length - 1
                        || flowerbed[i + 1] == 0);

                if (leftEmpty && rightEmpty) {
                    flowerbed[i] = 1;
                    n--;
                }
            }
        }

        return n == 0;
    }
}
