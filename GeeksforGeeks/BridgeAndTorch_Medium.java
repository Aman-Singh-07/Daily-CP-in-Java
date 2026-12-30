// https://www.geeksforgeeks.org/problems/bridge-and-torch-problem/1

class Solution {
    public int minTime(int[] times) {
        Arrays.sort(times);
        int n = times.length;
        if (n == 1) return times[0];
        int res = 0;
        int a = times[0];
        int b = times[1]; 
        while (n > 3) {
            int y = times[n - 2]; 
            int z = times[n - 1]; 

            int option1 = a + 2 * b + z;
            int option2 = 2 * a + y + z;
            res += Math.min(option1, option2);
            n -= 2;
        }

        if (n == 3) {
            int c = times[2]; 
            res += a + b + c;
        } else if (n == 2) {
            res += b;
        }

        return res;
    }
}
