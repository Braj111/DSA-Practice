class Solution {
    static void dfsUtil(int u, boolean[] vis,ArrayList<ArrayList<Integer>> adj) {
            vis[u] = true;

            for (int v : adj.get(u)) {
                if (!vis[v])
                    dfsUtil(v, vis, adj);
            }
        }
        static boolean isConnected(ArrayList<ArrayList<Integer>> adj) {
            int V = adj.size();
            boolean[] vis = new boolean[V];
            int i;
            for (i = 0; i < V; i++) {
                if (adj.get(i).size() > 0)
                    break;
            }
            if (i == V)
                return true;
            dfsUtil(i, vis, adj);
            for (i = 0; i < V; i++) {
                if (!vis[i] && adj.get(i).size() > 0)
                    return false;
            }

            return true;
        }

        static int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {
            int V = adj.size();
            if (!isConnected(adj))
                return 0;

            int odd = 0;
            for (int i = 0; i < V; i++) {
                if ((adj.get(i).size() & 1) == 1)
                    odd++;
            }
            if (odd > 2)
                return 0;
            return odd > 0 ? 1 : 2;
        }

}