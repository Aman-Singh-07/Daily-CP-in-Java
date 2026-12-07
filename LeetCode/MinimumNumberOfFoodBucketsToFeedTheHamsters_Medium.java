// https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/?envType=daily-question&envId=2026-12-07

class Solution {
    public int minimumBuckets(String hamsters) {
        if(hamsters.equals("H") || hamsters.contains("HHH") || hamsters.startsWith("HH") || hamsters.endsWith("HH")) return -1;

        int count=0;
        for(int i=0;i<hamsters.length();i++){
            if(hamsters.charAt(i)=='H') count++;
        }
        for(int i=1;i<hamsters.length()-1;i++){
            if(hamsters.charAt(i)=='.' && hamsters.charAt(i-1)=='H' && hamsters.charAt(i+1)=='H'){
                count--;
                i+=2;
            }
        }
        return count;
    }
}
