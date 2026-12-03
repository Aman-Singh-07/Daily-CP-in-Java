// https://www.geeksforgeeks.org/problems/fibonacci-sum1423/1

class Solution {
    public int fibSum(int n) {
        // code here
        long a=0;
        long b=1;
        long sum=1;
        for(int i=2;i<=n;i++){
            long c=(a+b)%1000000007;
            sum=(sum+c)%1000000007;
            a=b;
            b=c;
        }
        return (int) sum;
    }
}
