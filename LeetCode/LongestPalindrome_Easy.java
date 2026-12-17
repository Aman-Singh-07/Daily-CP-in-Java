// https://leetcode.com/problems/longest-palindrome/

class Solution {
    public int longestPalindrome(String s) {
        int[] freq=new int[128];
        for(int i=0;i<s.length();i++) freq[s.charAt(i)]++;
        int res=0;
        int j=0;
        boolean isTrue=false;
        for(int i=0;i<128;i++){
            if(freq[i]%2==0) res+=freq[i];
            else{
                isTrue=true;
                res+=freq[i]-1;
            }
        }
        if(isTrue) j=1;
        return res+j;
    }
}
