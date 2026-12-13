class Solution {
    public static int
        longestCycle(ArrayList<ArrayList<Integer> > adj)
        {
            int V = adj.size();
            boolean[] visited = new boolean[V];
            int[] indegree = new int[V];
            for (int i = 0; i < V; i++) {
                if (!adj.get(i).isEmpty()) {
                    int nbr = adj.get(i).get(0);
                    indegree[nbr]++;
                }
            }
            Queue<Integer> q = new LinkedList<>();
            for (int i = 0; i < V; i++) {
                if (indegree[i] == 0) {
                    q.add(i);
                }
            }
            while (!q.isEmpty()) {
                int node = q.poll();
                visited[node] = true;

                if (!adj.get(node).isEmpty()) {
                    int nbr = adj.get(node).get(0);
                    indegree[nbr]--;
                    if (indegree[nbr] == 0) {
                        q.add(nbr);
                    }
                }
            }
            int ans = -1;

            for (int i = 0; i < V; i++) {
                if (!visited[i]) {
                    int nbr = adj.get(i).get(0);
                    int count = 1;
                    visited[i] = true;
                    while (nbr != i) {
                        visited[nbr] = true;
                        count++;
                        nbr = adj.get(nbr).get(0);
                    }
                    ans = Math.max(ans, count);
                }
            }

            return ans;
        }
        public static void
        addEdge(ArrayList<ArrayList<Integer> > adj, int u, int v)
        {
            adj.get(u).add(v);
        }

}