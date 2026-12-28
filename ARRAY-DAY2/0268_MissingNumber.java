/*
 * Problem: 268. Missing Number
 * Link: https://leetcode.com
 * 
 * 1. Brute Force Approach (Nested Loops):
 *    - Time Complexity: O(n^2)
 *    - Space Complexity: O(1)
 * 
 * 2. Better Approach (Boolean Frequency Array):
 *    - Time Complexity: O(n)
 *    - Space Complexity: O(n)
 * 
 * 3. Optimal Approach (Sum of First N Natural Numbers):
 *    - Time Complexity: O(n)
 *    - Space Complexity: O(1)
 */

public class MissingNumber {

    // Approach 1: Brute Force
    // Time Complexity: O(n^2) | Space Complexity: O(1)
    public int missingNumberBruteForce(int[] nums) {
        int n = nums.length;
        for (int i = 0; i <= n; i++) {
            boolean found = false;
            for (int j = 0; j < n; j++) {
                if (nums[j] == i) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                return i;
            }
        }
        return -1;
    }

    // Approach 2: Better (Extra Space)
    // Time Complexity: O(n) | Space Complexity: O(n)
    public int missingNumberBetter(int[] nums) {
        int n = nums.length;
        boolean[] freq = new boolean[n + 1];
        for (int i = 0; i < n; i++) {
            freq[nums[i]] = true;
        }
        for (int i = 0; i <= n; i++) {
            if (!freq[i]) {
                return i;
            }
        }
        return -1;
    }

    // Approach 3: Optimal (Math Formula)
    // Time Complexity: O(n) | Space Complexity: O(1)
    public int missingNumberOptimal(int[] nums) {
        int n = nums.length;
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum = sum + nums[i];
        }
        int maxSum = (n * (n + 1)) / 2;
        return maxSum - sum;
    }
}
