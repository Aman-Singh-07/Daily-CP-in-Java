// https://www.geeksforgeeks.org/problems/minimum-subsets-with-distinct-elements/1

class Solution {
    public int minSubsets(int[] arr) {
        // code here
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num:arr){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        int max=0;
        for(int num:map.values()){
            max=Math.max(max,num);
        }
        return max;
    }
}
