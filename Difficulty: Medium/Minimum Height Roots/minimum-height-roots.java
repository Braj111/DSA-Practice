class Solution {
    static ArrayList<Integer> minHeightRoot(ArrayList<ArrayList<Integer> > adj)
        {
            int V = adj.size();
            if (V < 2) {
                ArrayList<Integer> centroids = new ArrayList<>();
                for (int i = 0; i < V; i++)
                    centroids.add(i);
                return centroids;
            }
            int[] deg = new int[V];
            for (int i = 0; i < V; i++)
                deg[i] = adj.get(i).size();
            ArrayList<Integer> leaves = new ArrayList<>();
            for (int i = 0; i < V; i++)
                if (deg[i] == 1)
                    leaves.add(i);

            int remNodes = V;
            while (remNodes > 2) {
                int leafCount = leaves.size();
                remNodes -= leafCount;

                ArrayList<Integer> newLeaves
                    = new ArrayList<>();

                for (int i = 0; i < leafCount; i++) {
                    int leaf = leaves.get(i);

                    for (int neighbor : adj.get(leaf)) {
                        deg[neighbor]--;
                        if (deg[neighbor] == 1)
                            newLeaves.add(neighbor);
                    }
                    deg[leaf] = 0;
                }

                leaves = newLeaves;
            }
            ArrayList<Integer> result = new ArrayList<>();
            for (int leaf : leaves)
                result.add(leaf);

            return result;
        }
        static void addEdge(ArrayList<ArrayList<Integer> > adj,
                            int u, int v)
        {
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

}