// https://www.geeksforgeeks.org/problems/nth-term-in-product-of-previous-k-terms-series/1

class Solution {
    
    static final long MOD = 1000000007L;
    
    public int findNthTerm(int n, int[] arr) {
        int k = arr.length;
        
        long[] dp = new long[n + 1];
        long prod = 1;
        
        for (int i = 0; i < k; i++) {
            dp[i] = arr[i] % MOD;
            prod = (prod * dp[i]) % MOD;
        }
        
        dp[k] = prod;
        
        for (int i = k + 1; i <= n; i++) {
            prod = (prod * dp[i - 1]) % MOD;
            long inv = pow(dp[i - k - 1], MOD - 2);
            prod = (prod * inv) % MOD;
            dp[i] = prod;
        }
        
        return (int) dp[n];
    }

    public long pow(long a, long b) {
        long res=1;
        a%=MOD;
        while(b>0){
            if(b%2!=0){
                res=(res*a)%MOD;
            }
            a=(a*a)%MOD;
            b/=2;
        }
        return res;
    }
}
