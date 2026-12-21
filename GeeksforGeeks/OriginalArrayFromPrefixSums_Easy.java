// https://www.geeksforgeeks.org/problems/original-array-from-prefix-sums/1

class Solution {
    public ArrayList<Integer> decodeArray(int[] presum) {
        // code here
        ArrayList<Integer> list=new ArrayList<>();
        list.add(presum[0]);
        for(int i=1;i<presum.length;i++){
            list.add(presum[i]-presum[i-1]);
        }
        return list;
        
    }
}
