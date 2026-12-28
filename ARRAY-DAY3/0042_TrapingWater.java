/*
 * Problem: 42. Trapping Rain Water
 * Link: https://leetcode.com
 * 
 * Better Approach (Prefix and Suffix Max Arrays):
 * - Time Complexity: O(n)
 * - Space Complexity: O(n)
 */

public class TrappingRainWater {

    // Approach: Prefix and Suffix Max Arrays
    // Time Complexity: O(n) | Space Complexity: O(n)
    public int trap(int[] height) {
        int n = height.length;
        if (n == 0) {
            return 0;
        }
        int[] prefix = new int[n];
        int[] suffix = new int[n];

        prefix[0] = height[0];
        for (int i = 1; i < n; i++) {
            prefix[i] = Math.max(height[i], prefix[i - 1]);
        }

        suffix[n - 1] = height[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            suffix[i] = Math.max(height[i], suffix[i + 1]);
        }

        int waterlogged = 0;
        for (int i = 0; i < n; i++) {
            waterlogged += Math.min(prefix[i], suffix[i]) - height[i];
        }
        return waterlogged;
    }
}
