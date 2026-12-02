// https://leetcode.com/problems/beautiful-array/

class Solution {
    public int[] beautifulArray(int n) {
        ArrayList<Integer> list=new ArrayList<>();
        list.add(1);
        while(list.size()<n){
            ArrayList<Integer> temp=new ArrayList<>();
            for(int num:list){
                if(num*2-1<=n) temp.add(2*num-1);
            }
            for(int num:list){
                if(num*2<=n) temp.add(2*num);
            }
            list=temp;
        }
        int[] res=new int[n];
        for(int i=0;i<n;i++){
            res[i]=list.get(i);
        }
        return res;

    }
}
