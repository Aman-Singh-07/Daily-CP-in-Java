// https://leetcode.com/problems/first-matching-character-from-both-ends/description/?envType=daily-question&envId=2026-12-04

class Solution {
    public int firstMatchingIndex(String s) {
        int n=s.length();
        for(int i=0;i<=n-i-1;i++){
            if(s.charAt(i)==s.charAt(n-i-1)) return i;
        }
        return -1;
    }
}
