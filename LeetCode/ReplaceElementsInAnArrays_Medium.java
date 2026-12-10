// https://leetcode.com/problems/replace-elements-in-an-array/description/?envType=daily-question&envId=2026-12-10

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int i=0;i<operations.length;i++){
            int idx=map.get(operations[i][0]);
            nums[idx]=operations[i][1];
            map.remove(operations[i][0]);
            map.put(operations[i][1],idx);
        }
        return nums;
    }
}
