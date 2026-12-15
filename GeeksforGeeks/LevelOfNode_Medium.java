// https://www.geeksforgeeks.org/problems/level-of-nodes-1587115620/1

class Solution {
    public int nodeLevel(ArrayList<ArrayList<Integer>> adj, int x) {
        // code here
        boolean[] visited=new boolean[adj.size()];
        Queue<Integer> queue=new LinkedList<>();
        int[] level=new int[adj.size()];
        visited[0]=true;
        queue.add(0);
        level[0]=0;
        
        while(!queue.isEmpty()){
            int node=queue.poll();
            if(node==x) return level[node];
            for(int val:adj.get(node)){
                if(!visited[val]){
                    visited[val]=true;
                    level[val]=level[node]+1;
                    queue.add(val);
                }
            }
        }
        return -1;
    }
}
