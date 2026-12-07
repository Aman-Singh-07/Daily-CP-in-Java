// https://www.geeksforgeeks.org/problems/swap-two-nibbles-in-a-byte0446/1?source=explore

class Solution {
    static int swapNibbles(int n) {
        // code here
        int one=n%16;
        int two=n/16;
        return one*16+two;
    }
}
