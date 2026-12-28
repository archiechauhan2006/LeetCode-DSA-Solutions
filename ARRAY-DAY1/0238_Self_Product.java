/*
 * Problem: 238. Product of Array Except Self
 * Link: https://leetcode.com
 * 
 * 1. Brute Force Approach (Nested Loops):
 *    - Time Complexity: O(n^2)
 *    - Space Complexity: O(1) (excluding output array)
 * 
 * 2. Better / Optimal Approach (Prefix and Suffix Product Arrays):
 *    - Time Complexity: O(n)
 *    - Space Complexity: O(n)
 */

public class ProductOfArrayExceptSelf {

    // Approach 1: Brute Force
    // Time Complexity: O(n^2) | Space Complexity: O(1)
    public int[] productExceptSelfBruteForce(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        for (int i = 0; i < n; i++) {
            int product = 1;
            for (int j = 0; j < n; j++) {
                if (i != j) {
                    product = product * nums[j];
                }
            }
            ans[i] = product;
        }
        return ans;
    }

    // Approach 2: Prefix and Suffix Arrays
    // Time Complexity: O(n) | Space Complexity: O(n)
    public int[] productExceptSelfOptimal(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        int[] prefix = new int[n];
        int[] suffix = new int[n];

        prefix[0] = 1;
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] * nums[i - 1];
        }
        suffix[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] * nums[i + 1];
        }
        for (int i = 0; i < n; i++) {
            ans[i] = prefix[i] * suffix[i];
        }
        return ans;
    }
}
