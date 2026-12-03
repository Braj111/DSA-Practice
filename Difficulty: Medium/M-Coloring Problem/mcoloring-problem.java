class Solution {
    static boolean issafe(int vertex, int col, ArrayList<ArrayList<Integer>> adj, ArrayList<Integer> color) {
            for (int it : adj.get(vertex)) {
                if (color.get(it) != -1 && col == color.get(it))
                    return false;
            }
            return true;
        }
        static boolean cancolor(int vertex, int m, ArrayList<ArrayList<Integer>> adj, ArrayList<Integer> color) {
            if (vertex == color.size())
                return true;
            for (int i = 0; i < m; i++) {
                if (issafe(vertex, i, adj, color)) {
                    color.set(vertex, i);

                    if (cancolor(vertex + 1, m, adj, color))
                        return true;

                    color.set(vertex, -1);
                }
            }
            return false;
        }

        static boolean graphColoring(ArrayList<ArrayList<Integer>> adj, int m) {
            int v = adj.size();

            ArrayList<Integer> color = new ArrayList<>(Collections.nCopies(v, -1));
            return cancolor(0, m, adj, color);
        }

}