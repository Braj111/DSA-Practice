class Solution {
    static void dfs1(int node, ArrayList<ArrayList<Integer>> graph,
                         boolean[] visited, ArrayList<Integer> order) {
            visited[node] = true;

            for (int next : graph.get(node)) {
                if (!visited[next])
                    dfs1(next, graph, visited, order);
            }

            order.add(node);
        }

        static void dfs2(int node, ArrayList<ArrayList<Integer>> graphT,
                         int[] component, int id) {
            component[node] = id;

            for (int next : graphT.get(node)) {
                if (component[next] == -1)
                    dfs2(next, graphT, component, id);
            }
        }

        static int reachableRooms(int n, int[][] gates) {
            ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
            ArrayList<ArrayList<Integer>> graphT = new ArrayList<>();

            for (int i = 0; i <= n; i++) {
                graph.add(new ArrayList<>());
                graphT.add(new ArrayList<>());
            }

            for (int[] edge : gates) {
                int u = edge[0];
                int v = edge[1];

                graph.get(u).add(v);
                graphT.get(v).add(u);
            }

            boolean[] visited = new boolean[n + 1];
            ArrayList<Integer> order = new ArrayList<>();

            for (int i = 1; i <= n; i++) {
                if (!visited[i])
                    dfs1(i, graph, visited, order);
            }
            int[] component = new int[n + 1];
            Arrays.fill(component, -1);

            int componentCount = 0;

            Collections.reverse(order);

            for (int node : order) {
                if (component[node] == -1)
                    dfs2(node, graphT, component, componentCount++);
            }

            int[] outDegree = new int[componentCount];
            int[] componentSize = new int[componentCount];
            for (int i = 1; i <= n; i++)
                componentSize[component[i]]++;
            for (int[] edge : gates) {
                int u = edge[0];
                int v = edge[1];

                if (component[u] != component[v])
                    outDegree[component[u]]++;
            }
            int sink = -1;

            for (int i = 0; i < componentCount; i++) {
                if (outDegree[i] == 0) {
                    if (sink != -1)
                        return 0;

                    sink = i;
                }
            }
            return componentSize[sink];
        }
}