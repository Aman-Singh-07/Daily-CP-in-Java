// https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/description/?envType=daily-question&envId=2026-12-19

class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int index = 0;
        for (String word : words) {
            if (index == s.length()) {
                return true;
            }
            if (!s.startsWith(word, index)) {
                return false;
            }
            index += word.length();
        }
        return index == s.length();
    }
}
