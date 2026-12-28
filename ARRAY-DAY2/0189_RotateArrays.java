/*
 * Problem: 189. Rotate Array
 * Link: https://leetcode.com
 * 
 * 1. Brute Force Approach (Rotate One by One - TLE on large inputs):
 *    - Time Complexity: O(n * k) -> O(n^2) in worst case
 *    - Space Complexity: O(1)
 * 
 * 2. Optimal Approach (Three-Step Array Reversal):
 *    - Time Complexity: O(n)
 *    - Space Complexity: O(1)
 */

public class RotateArray {

    // Approach 1: Brute Force (TLE)
    // Time Complexity: O(n^2) | Space Complexity: O(1)
    public void rotateBruteForce(int[] nums, int k) {
        int n = nums.length;
        k = k % n;
        for (int i = 0; i < k; i++) {
            int last = nums[n - 1];
            for (int j = n - 1; j > 0; j--) {
                nums[j] = nums[j - 1];
            }
            nums[0] = last;
        }
    }

    // Approach 2: Optimal (Reversal Algorithm)
    // Time Complexity: O(n) | Space Complexity: O(1)
    public void rotateOptimal(int[] nums, int k) {
        int n = nums.length;
        k = k % n;

        reverse(nums, 0, n - 1); // Reverse complete array
        reverse(nums, 0, k - 1); // Reverse first k elements
        reverse(nums, k, n - 1); // Reverse remaining elements after k
    }

    private void reverse(int[] nums, int start, int end) {
        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }
}
