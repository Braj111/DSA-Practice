class Solution {
    int findParent(int node, int[] parent)
        {
            if (parent[node] == node)
                return node;

            return parent[node] = findParent(parent[node], parent);
        }
        boolean unionSets(int u, int v, int[] parent, int[] rank)
        {
            int pu = findParent(u, parent);
            int pv = findParent(v, parent);
            if (pu == pv)
                return false;
            if (rank[pu] < rank[pv])
                parent[pu] = pv;
            else if (rank[pu] > rank[pv])
                parent[pv] = pu;
            else
            {
                parent[pv] = pu;
                rank[pu]++;
            }

            return true;
        }

        boolean isTree(int V, int[][] edges)
        {
            if (edges.length != V - 1)
                return false;
            int[] parent = new int[V];
            int[] rank = new int[V];

            for (int i = 0; i < V; i++)
                parent[i] = i;
            for (int[] edge : edges)
            {
                int u = edge[0];
                int v = edge[1];
                if (!unionSets(u, v, parent, rank))
                    return false;
            }
            return true;
        }
}