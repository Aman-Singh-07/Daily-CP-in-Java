// https://www.geeksforgeeks.org/problems/minimum-number-of-edges-between-two-vertices/1

class Solution {
    public int minEdges(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        int V = adj.size();
        int[] dist = new int[V];
        Arrays.fill(dist, -1);

        Queue<Integer> queue = new LinkedList<>();

        dist[u] = 0;
        queue.offer(u);

        while (!queue.isEmpty()) {
            int curr = queue.poll();

            for (int neighbor : adj.get(curr)) {
                if (dist[neighbor] == -1) {
                    dist[neighbor] = dist[curr] + 1;
                    if (neighbor == v) {
                        return dist[neighbor];
                    }
                    queue.offer(neighbor);
                }
            }
        }

        return -1;
    }
}
