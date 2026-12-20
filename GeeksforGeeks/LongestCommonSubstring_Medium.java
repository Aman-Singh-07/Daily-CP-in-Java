// https://www.geeksforgeeks.org/problems/longest-common-substring1452/1

class Solution {
    public int longCommSubstr(String s1, String s2) {
        // code here
        int a=s1.length();
        int b=s2.length();
        String a1;
        String a2;
        if(a>b){
            a1=s1;
            a2=s2;
        }
        else{
            a1=s2;
            a2=s1;
        }
        int i=0;
        int j=0;
        int max=0;
        while(j<a2.length()){
            if(a1.contains(a2.substring(i,Math.min(j+1,a2.length())))){
                j++;
            }else{
                max=Math.max(max,j-i);
                i++;
                j=i;
                j+=max;
            }
        }
        max=Math.max(max,j-i);
        return max;
    }
}
