// https://leetcode.com/problems/longest-non-decreasing-subarray-after-replacing-at-most-one-element/description/?envType=daily-question&envId=2026-12-16

class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        int[] left = new int[n];
        int[] right = new int[n];
        left[0] = 1;
        right[n - 1] = 1;

        for (int i = 1; i < n; i++) 
            left[i] = (nums[i] >= nums[i - 1]) ? left[i - 1] + 1 : 1;

        for (int i = n - 2; i >= 0; i--) 
            right[i] = (nums[i] <= nums[i + 1]) ? right[i + 1] + 1 : 1;

        int res = Math.max(1 + right[1], left[n - 2] + 1);
        for (int i = 1; i < n - 1; i++) {
            if (nums[i - 1] <= nums[i + 1]) {
                res = Math.max(res, left[i - 1] + 1 + right[i + 1]);
            } else {
                res = Math.max(res, Math.max(left[i - 1] + 1, 1 + right[i + 1]));
            }
        }
        return res;
    }
}
