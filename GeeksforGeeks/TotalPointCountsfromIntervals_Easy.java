// https://www.geeksforgeeks.org/problems/total-point-counts-from-intervals/1

class Solution {
    public int[] pointCounts(int n, int[][] intervals) {
        int[] diff = new int[n];
        for (int[] interval : intervals) {
            int start = interval[0];
            int end = interval[1];
            int val = interval[2];
            diff[start] += val;
            if (end + 1 < n) {
                diff[end + 1] -= val;
            }
        }
        for (int i = 1; i < n; i++) {
            diff[i] += diff[i - 1];
        }

        return diff;
    }
}
