/*
 * Problem: 217. Contains Duplicate
 * Link: https://leetcode.com
 * 
 * 1. Brute Force Approach (Nested Loops - TLE on large inputs):
 *    - Time Complexity: O(n^2)
 *    - Space Complexity: O(1)
 * 
 * 2. Better Approach (Sorting):
 *    - Time Complexity: O(n log n)
 *    - Space Complexity: O(1) (ignoring recursion stack space of Arrays.sort)
 * 
 * 3. Optimal Approach (Using HashSet):
 *    - Time Complexity: O(n)
 *    - Space Complexity: O(n)
 */

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicate {

    // Approach 1: Brute Force (TLE)
    // Time Complexity: O(n^2) | Space Complexity: O(1)
    public boolean containsDuplicateBruteForce(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (nums[i] == nums[j]) {
                    return true;
                }
            }
        }
        return false;
    }

    // Approach 2: Better (Sorting)
    // Time Complexity: O(n log n) | Space Complexity: O(1)
    public boolean containsDuplicateBetter(int[] nums) {
        Arrays.sort(nums);
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1]) {
                return true;
            }
        }
        return false;
    }

    // Approach 3: Optimal (HashSet)
    // Time Complexity: O(n) | Space Complexity: O(n)
    public boolean containsDuplicateOptimal(int[] nums) {
        Set<Integer> hashset = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            if (!hashset.add(nums[i])) {
                return true;
            }
        }
        return false;
    }
}
