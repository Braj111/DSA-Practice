class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        // code here
        int V = adj.size();
        PriorityQueue<int[]> pq =
            new PriorityQueue<>((a, b) -> a[0] - b[0]);

        boolean[] visited = new boolean[V];
        int res = 0;
        pq.add(new int[]{0, 0});

        while (!pq.isEmpty()) {

            int[] p = pq.poll();
            int wt = p[0];
            int u = p[1];

            if (visited[u])
                continue;

            res += wt;
            visited[u] = true;
            for (ArrayList<Integer> v : adj.get(u)) {
                if (!visited[v.get(0)]) {
                    pq.add(new int[]{v.get(1), v.get(0)});
                }
            }
        }

        return res;
    }
}