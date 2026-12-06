class Solution {
    static void fillOrder(int u, ArrayList<ArrayList<Integer>> adj,
                              boolean[] visited, Stack<Integer> st) {
            visited[u] = true;

            for (int v : adj.get(u)) {
                if (!visited[v])
                    fillOrder(v, adj, visited, st);
            }
            st.push(u);
        }
        static void dfsTranspose(int u, ArrayList<ArrayList<Integer>> transpose,
                                 boolean[] visited) {
            visited[u] = true;

            for (int v : transpose.get(u)) {
                if (!visited[v])
                    dfsTranspose(v, transpose, visited);
            }
        }

        static int countSCC(ArrayList<ArrayList<Integer>> adj) {
            int n = adj.size();
            ArrayList<ArrayList<Integer>> transpose = new ArrayList<>();

            for (int i = 0; i < n; i++)
                transpose.add(new ArrayList<>());
            for (int u = 0; u < n; u++) {
                for (int v : adj.get(u))
                    transpose.get(v).add(u);
            }

            Stack<Integer> st = new Stack<>();
            boolean[] visited = new boolean[n];
            for (int i = 0; i < n; i++) {
                if (!visited[i])
                    fillOrder(i, adj, visited, st);
            }
            Arrays.fill(visited, false);

            int sccCount = 0;
            while (!st.empty()) {
                int u = st.pop();

                if (!visited[u]) {
                    dfsTranspose(u, transpose, visited);
                    sccCount++;
                }
            }

            return sccCount;
        }

}