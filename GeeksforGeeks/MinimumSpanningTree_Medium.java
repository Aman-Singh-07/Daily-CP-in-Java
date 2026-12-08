// https://www.geeksforgeeks.org/problems/minimum-spanning-tree/1

class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int V = adj.size();
        boolean[] visited = new boolean[V];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        pq.offer(new int[]{0, 0});

        int mstWeight = 0;
        int edgesIncluded = 0;

        while (!pq.isEmpty() && edgesIncluded < V) {
            int[] curr = pq.poll();
            int u = curr[0];
            int weight = curr[1];

            if (visited[u]) {
                continue;
            }

            visited[u] = true;
            mstWeight += weight;
            edgesIncluded++;
            for (ArrayList<Integer> edge : adj.get(u)) {
                int v = edge.get(0);
                int w = edge.get(1);

                if (!visited[v]) {
                    pq.offer(new int[]{v, w});
                }
            }
        }

        return mstWeight;
    }
}
