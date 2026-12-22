// https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/?envType=daily-question&envId=2026-12-22

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq=new int[26];
        for(int i=0;i<s.length();i++){
            freq[s.charAt(i)-'a']++;
        }
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        for(int num:freq){
            if(num!=0) pq.add(num);
        }
        int count=0;
        while(pq.size()>k){
            count+=pq.poll();
        }
        return count;
    }
}
