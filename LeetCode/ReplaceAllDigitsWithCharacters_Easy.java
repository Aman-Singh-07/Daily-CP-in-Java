// https://leetcode.com/problems/replace-all-digits-with-characters/description/?envType=daily-question&envId=2026-12-13

class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();
        sb.append(s.charAt(0));
        for(int i=1;i<s.length();i++){
            if(i%2!=0) sb.append((char)(s.charAt(i-1)-'a'+(s.charAt(i)-'0')+'a'));
            else sb.append(s.charAt(i));
        }
        return sb.toString();
    }
}
