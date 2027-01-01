// https://www.geeksforgeeks.org/problems/split-into-subsequences/1

class Solution {
    public int minDecreasingSub(ArrayList<Integer> arr) {
        ArrayList<Integer> tails = new ArrayList<>();

        for (int num : arr) {
            int low = 0, high = tails.size() - 1;
            int idx = -1;

            while (low <= high) {
                int mid = low + (high - low) / 2;
                if (tails.get(mid) > num) {
                    idx = mid;
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }
            if (idx == -1) {
                tails.add(num);
            } else {
                tails.set(idx, num);
            }
        }

        return tails.size();
    }
}
