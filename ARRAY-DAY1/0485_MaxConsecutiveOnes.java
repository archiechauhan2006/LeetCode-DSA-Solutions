/*
 * Problem: 485. Max Consecutive Ones
 * Link: https://leetcode.com
 * 
 * Optimal Approach (Single Pass Counter):
 * - Time Complexity: O(n)
 * - Space Complexity: O(1)
 */

public class MaxConsecutiveOnes {

    // Optimal Approach
    // Time Complexity: O(n) | Space Complexity: O(1)
    public int findMaxConsecutiveOnes(int[] nums) {
        int count = 0;
        int maxCount = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 1) {
                count++;
            } else {
                count = 0;
            }
            maxCount = Math.max(maxCount, count);
        }
        return maxCount;
    }
}
