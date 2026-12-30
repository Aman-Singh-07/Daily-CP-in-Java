// https://leetcode.com/problems/kth-distinct-string-in-an-array/description/?envType=daily-question&envId=2026-12-30

class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map=new HashMap<>();
        for(String s:arr){
           map.put(s,map.getOrDefault(s,0)+1);
        }
        for(String s:arr){
            if(map.get(s)==1){
                if(k==1) return s;
                k--;
            }
        }
        return "";
    }
}
