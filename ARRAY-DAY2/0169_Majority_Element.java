/*
 * Problem: 169. Majority Element
 * 
 * 
 * 1. Brute Force Approach (Nested Frequency Count - TLE on large inputs):
 *    - Time Complexity: O(n^2)
 *    - Space Complexity: O(1)
 * 
 * 2. Better Approach (Sorting):
 *    - Time Complexity: O(n log n)
 *    - Space Complexity: O(1)
 * 
 * 3. Optimal Approach (Boyer-Moore Voting Algorithm):
 *    - Time Complexity: O(n)
 *    - Space Complexity: O(1)
 */

import java.util.Arrays;

public class MajorityElement {

    // Approach 1: Brute Force (TLE)
    // Time Complexity: O(n^2) | Space Complexity: O(1)
    public int majorityElementBruteForce(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = 0; j < n; j++) {
                if (nums[i] == nums[j]) {
                    count++;
                }
            }
            if (count > n / 2) {
                return nums[i];
            }
        }
        return -1;
    }

    // Approach 2: Better (Sorting)
    // Time Complexity: O(n log n) | Space Complexity: O(1)
    public int majorityElementBetter(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        return nums[n / 2];
    }

    // Approach 3: Optimal (Boyer-Moore Voting Algorithm)
    // Time Complexity: O(n) | Space Complexity: O(1)
    public int majorityElementOptimal(int[] nums) {
        int n = nums.length;
        int candidate = 0;
        int vote = 0;
        for (int i = 0; i < n; i++) {
            if (vote == 0) {
                candidate = nums[i];
                vote = 1;
            } else if (nums[i] == candidate) {
                vote++;
            } else {
                vote--;
            }
        }
        return candidate;
    }
}
