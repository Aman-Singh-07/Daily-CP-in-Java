// https://www.geeksforgeeks.org/problems/smaller-with-same-set-bit-count/1?source=explore

class Solution {
    public int countSmaller(int n) {
        int ones = Integer.bitCount(n);
        int res = 0;
        for (int i = 30; i >= 0 && ones > 0; i--) {
            if ((n & (1 << i)) != 0) {
                res += nCr(i, ones);
                ones--;
            }
        }
        return res;
    }

    public int nCr(int n, int r) {
        if (r < 0 || r > n) return 0;
        if (r == 0 || r == n) return 1;
        if (r > n / 2) r = n - r;

        long res = 1;
        for (int i = 1; i <= r; i++) {
            res = res * (n - i + 1) / i;
        }
        return (int) res;
    }
}
