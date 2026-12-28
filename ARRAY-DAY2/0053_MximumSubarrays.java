/*
 * Problem: 53. Maximum Subarray
 * Link: https://leetcode.com
 * 
 * 1. Brute Force Approach (Nested Loops - TLE on large inputs):
 *    - Time Complexity: O(n^2)
 *    - Space Complexity: O(1)
 * 
 * 2. Optimal Approach (Kadane's Algorithm):
 *    - Time Complexity: O(n)
 *    - Space Complexity: O(1)
 */

public class MaximumSubarray {

    // Approach 1: Brute Force (TLE)
    // Time Complexity: O(n^2) | Space Complexity: O(1)
    public int maxSubArrayBruteForce(int[] nums) {
        int maxSum = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            int sum = 0;
            for (int j = i; j < nums.length; j++) {
                sum = sum + nums[j];
                maxSum = Math.max(maxSum, sum);
            }
        }
        return maxSum;
    }

    // Approach 2: Optimal (Kadane's Algorithm)
    // Time Complexity: O(n) | Space Complexity: O(1)
    public int maxSubArrayOptimal(int[] nums) {
        int maxSum = Integer.MIN_VALUE;
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum = sum + nums[i];

            if (sum > maxSum) {
                maxSum = sum;
            }
            if (sum < 0) {
                sum = 0;
            }
        }
        return maxSum;
    }
}
