/*
 * Problem: 128. Longest Consecutive Sequence
 * Link: https://leetcode.com
 * 
 * 1. Brute Force Approach (Linear Search for Next Consecutive Element):
 *    - Time Complexity: O(n^3)
 *    - Space Complexity: O(1)
 * 
 * 2. Better Approach (Sorting):
 *    - Time Complexity: O(n log n)
 *    - Space Complexity: O(1)
 * 
 * 3. Optimal Approach (Using HashSet):
 *    - Time Complexity: O(n)
 *    - Space Complexity: O(n)
 */

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class LongestConsecutiveSequence {

    // Approach 1: Brute Force
    // Time Complexity: O(n^3) | Space Complexity: O(1)
    public int longestConsecutiveBruteForce(int[] nums) {
        int longest = 0;
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            int current = nums[i];
            int length = 1;

            while (true) {
                boolean found = false;
                for (int j = 0; j < n; j++) {
                    if (nums[j] == current + 1) {
                        found = true;
                        break;
                    }
                }
                if (found) {
                    current++;
                    length++;
                } else {
                    break;
                }
            }
            longest = Math.max(longest, length);
        }
        return longest;
    }

    // Approach 2: Better (Sorting)
    // Time Complexity: O(n log n) | Space Complexity: O(1)
    public int longestConsecutiveBetter(int[] nums) {
        int n = nums.length;
        if (n == 0) {
            return 0;
        }
        Arrays.sort(nums);
        int length = 1;
        int longest = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i] == nums[i - 1]) {
                continue;
            }
            if (nums[i] == nums[i - 1] + 1) {
                length++;
            } else {
                length = 1;
            }
            longest = Math.max(longest, length);
        }
        return longest;
    }

    // Approach 3: Optimal (HashSet)
    // Time Complexity: O(n) | Space Complexity: O(n)
    public int longestConsecutiveOptimal(int[] nums) {
        int n = nums.length;
        Set<Integer> set = new HashSet<>();
        int longest = 0;
        for (int i = 0; i < n; i++) {
            set.add(nums[i]);
        }
        for (int current : set) {
            if (!set.contains(current - 1)) {
                int correctNumber = current;
                int length = 1;

                while (set.contains(correctNumber + 1)) {
                    correctNumber = correctNumber + 1;
                    length++;
                }
                longest = Math.max(longest, length);
            }
        }
        return longest;
    }
}
