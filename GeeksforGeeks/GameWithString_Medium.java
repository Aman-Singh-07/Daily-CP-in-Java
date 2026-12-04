// https://www.geeksforgeeks.org/problems/game-with-string4100/1?source=explore

class Solution {
    
    public class Pair{
        int num;
        int idx;
        Pair(int num,int idx){
            this.num=num;
            this.idx=idx;
        }
    }
    public int minValue(String s, int k) {
        // code here
        int[] freq=new int[26];
        for(char ch:s.toCharArray()) freq[ch-'a']++;
        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> Integer.compare(b.num, a.num));
        for(int i=0;i<26;i++) if(freq[i]!=0) pq.add(new Pair(freq[i],i));
        if(pq.size()==1){
            Pair p=pq.poll();
            int a=p.num;
            a-=k;
            k=0;
            pq.add(new Pair(a,p.idx));
        }
        while(k>0){
            Pair aP=pq.poll();
            Pair bP=pq.poll();
            int a=aP.num;
            int b=bP.num;
            int min=Math.min(a-b,k);
            if(min==0 && k>0) min=1;
            a-=min;
            k-=min;
            pq.add(new Pair(a,aP.idx));
            pq.add(new Pair(b,bP.idx));
        }
        long sum=0;
        while(!pq.isEmpty()){
            Pair p=pq.poll();
            sum+=p.num*p.num;
        }
        return (int) sum;
        
    }
}
