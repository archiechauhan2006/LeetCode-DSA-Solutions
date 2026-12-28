/*
 * Problem: 283. Move Zeroes
 * Link: https://leetcode.com
 * 
 * 1. Brute Force Approach (Using Extra Array):
 *    - Time Complexity: O(n)
 *    - Space Complexity: O(n)
 * 
 * 2. Optimal Approach (Two Pointers - In-Place):
 *    - Time Complexity: O(n)
 *    - Space Complexity: O(1)
 */

public class MoveZeroes {

    // Approach 1: Brute Force
    // Time Complexity: O(n) | Space Complexity: O(n)
    public void moveZeroesBruteForce(int[] nums) {
        int n = nums.length;
        int[] temp = new int[n];
        int j = 0;

        for (int i = 0; i < n; i++) {
            if (nums[i] != 0) {
                temp[j] = nums[i];
                j++;
            }
        }
        for (int i = 0; i < n; i++) {
            nums[i] = temp[i];
        }
    }

    // Approach 2: Optimal (Two Pointers)
    // Time Complexity: O(n) | Space Complexity: O(1)
    public void moveZeroesOptimal(int[] nums) {
        int n = nums.length;
        int j = 0;
        for (int i = 0; i < n; i++) {
            if (nums[i] != 0) {
                if (i != j) {
                    int temp = nums[i];
                    nums[i] = nums[j];
                    nums[j] = temp;
                }
                j++;
            }
        }
    }
}
