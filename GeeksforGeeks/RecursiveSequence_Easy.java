// https://www.geeksforgeeks.org/problems/recursive-sequence1611/1?source=explore

class Solution {
    public long sequence(int n) {
        long mod = 1000000007;
        long sum = 0;
        long curr = 1;
        for (int i = 1; i <= n; i++) {
            long termProduct = 1;
            for (int j = 1; j <= i; j++) {
                termProduct = (termProduct * curr) % mod;
                curr++;
            }
            sum = (sum + termProduct) % mod;
        }
        return sum;
    }
}
