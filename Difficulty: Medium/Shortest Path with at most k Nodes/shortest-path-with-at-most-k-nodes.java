class Solution {
    public int findCheapestCost(int V, int[][] edges, int src, int dst, int k) {
        // code here
        int maxCost = 1000000;
                int[] cost = new int[V];

                Arrays.fill(cost, maxCost);

                cost[src] = 0;
                for (int i = 0; i <= k; i++) {

                    int[] curr = cost.clone();

                    for (int[] edge : edges) {

                        int u = edge[0];
                        int v = edge[1];
                        int wt = edge[2];
                        if (cost[u] != maxCost) {
                            curr[v] = Math.min(curr[v], cost[u] + wt);
                        }
                    }

                    cost = curr;
                }
                if (cost[dst] == maxCost)
                    return -1;

                return cost[dst];
    }
}