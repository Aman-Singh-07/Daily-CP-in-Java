// https://leetcode.com/problems/sum-of-unique-elements/

class Solution {
    public int sumOfUnique(int[] nums) {
        int sum = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int num : nums)
            map.put(num, map.getOrDefault(num, 0) + 1);
        for (Map.Entry<Integer, Integer> mp : map.entrySet()) {
            if (mp.getValue() == 1) {
                sum += mp.getKey();
            }
        }
        return sum;
    }
}
