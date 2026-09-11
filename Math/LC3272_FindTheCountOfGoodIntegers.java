/*
 * LeetCode Problem #3272 - Find the Count of Good Integers
 *
 * Difficulty: Hard
 * Topic: Math, Combinatorics, HashSet
 *
 * Problem Link:
 * https://leetcode.com/problems/find-the-count-of-good-integers/
 *
 * Approach:
 * Generate all n-digit palindromes and check whether they are
 * divisible by k.
 *
 * For every valid palindrome, store its digit-frequency pattern
 * in a set. This avoids counting the same collection of digits
 * multiple times.
 *
 * For each unique digit pattern, calculate how many n-digit
 * permutations can be formed without a leading zero.
 *
 * Time Complexity: O(10^(ceil(n / 2)) * n)
 * Space Complexity: O(number of unique digit patterns)
 */

import java.util.*;

class Solution {
    public long countGoodIntegers(int n, int k) {

        int half = (n + 1) / 2;
        long start = (long) Math.pow(10, half - 1);
        long end = (long) Math.pow(10, half);

        Set<String> patterns = new HashSet<>();

        for (long num = start; num < end; num++) {

            String left = String.valueOf(num);
            StringBuilder palindrome = new StringBuilder(left);

            int startIndex = n % 2 == 0 ? left.length() - 1 : left.length() - 2;

            for (int i = startIndex; i >= 0; i--) {
                palindrome.append(left.charAt(i));
            }

            long value = Long.parseLong(palindrome.toString());

            if (value % k != 0) {
                continue;
            }

            int[] count = new int[10];

            for (char digit : palindrome.toString().toCharArray()) {
                count[digit - '0']++;
            }

            patterns.add(Arrays.toString(count));
        }

        long answer = 0;

        for (String pattern : patterns) {

            String[] parts = pattern
                    .substring(1, pattern.length() - 1)
                    .split(", ");

            int[] count = new int[10];

            for (int i = 0; i < 10; i++) {
                count[i] = Integer.parseInt(parts[i]);
            }

            answer += countPermutations(count, n);
        }

        return answer;
    }

    private long countPermutations(int[] count, int n) {

        long total = factorial(n);

        for (int value : count) {
            total /= factorial(value);
        }

        if (count[0] > 0) {

            long invalid = factorial(n - 1);

            invalid /= factorial(count[0] - 1);

            for (int i = 1; i < 10; i++) {
                invalid /= factorial(count[i]);
            }

            total -= invalid;
        }

        return total;
    }

    private long factorial(int n) {

        long result = 1;

        for (int i = 2; i <= n; i++) {
            result *= i;
        }

        return result;
    }
}
