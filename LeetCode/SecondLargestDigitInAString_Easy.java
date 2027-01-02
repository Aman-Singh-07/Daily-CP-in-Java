// https://leetcode.com/problems/second-largest-digit-in-a-string/?envType=daily-question&envId=2027-01-02

class Solution {
    public int secondHighest(String s) {
        int[] freq=new int[10];
        for(char ch:s.toCharArray()){
            if(ch >= '0' && ch <= '9'){
                freq[ch-'0']++;
            }
        }
        boolean isTrue=false;
        for(int i=9;i>=0;i--){
            if(freq[i]!=0){
                if(isTrue){
                    return i;
                }
                isTrue=true;
            }
        }
        return -1;

    }
}
