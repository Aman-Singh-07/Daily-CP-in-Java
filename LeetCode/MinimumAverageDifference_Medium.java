// https://leetcode.com/problems/minimum-average-difference/description/?envType=daily-question&envId=2026-12-08

class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefixSum = new long[n];
        long[] suffixSum = new long[n];
        
        prefixSum[0] = nums[0];
        for (int i = 1; i < n; i++) {
            prefixSum[i] = prefixSum[i - 1] + nums[i];
        }
        
        suffixSum[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            suffixSum[i] = suffixSum[i + 1] + nums[i];
        }

        int idx = 0;
        long diff = Long.MAX_VALUE;
        
        for (int i = 0; i < n; i++) {
            long leftAvg = prefixSum[i] / (i + 1);
            long rightAvg = (i == n - 1) ? 0 : suffixSum[i + 1] / (n - (i + 1));
            
            long d = Math.abs(leftAvg - rightAvg);
            if (diff > d) {
                diff = d;
                idx = i;
            }
        }
        return idx;
    }
}
