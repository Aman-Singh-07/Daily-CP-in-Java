// https://www.geeksforgeeks.org/problems/lexicographically-largest-bitonic-sequence--104046/1

class Solution {
    public int[] bitonicArray(int n, int l, int r) {
        // code here
        int start=r-1;
        if(2+r-l<n) start-=(n-(2+r-l));
        if(start<l) return new int[]{-1};
        int[] arr=new int[n];
        int k=0;
        for(int i=start;i<=r;i++){
            arr[k++]=i;
        }
        while(k<n){
            r--;
            arr[k++]=r;
        }
        return arr;
        
    }
}
