// https://leetcode.com/problems/total-appeal-of-a-string/description/?envType=daily-question&envId=2026-12-23

import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        long res = 0;
        long currSum = 0;
        int[] lastPos = new int[26];
        Arrays.fill(lastPos, -1);
        
        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            currSum += (i - lastPos[c]);
            res += currSum;
            lastPos[c] = i;
        }
        
        return res;
    }
}
