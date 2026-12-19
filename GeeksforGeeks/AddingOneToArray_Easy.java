// https://www.geeksforgeeks.org/problems/adding-one2529/1?source=explore

class Solution {
    ArrayList<Integer> addOne(int[] arr) {
        // code here
        int carry=1;
        for(int i=arr.length-1;i>=0;i--){
            if(carry==1){
                arr[i]=arr[i]+1;
                if(arr[i]>=10) carry=1;
                else carry=0;
                arr[i]=arr[i]%10;
            }else break;
        }
        ArrayList<Integer> list=new ArrayList<>();
        if(carry==1) list.add(1);
        for(int num:arr) list.add(num);
        return list;
    }
}
