class Solution {
    static void dfsPrune(int curr,
                             ArrayList<ArrayList<Integer> > adj,
                             boolean[] visited)
        {
            if (visited[curr])
                return;
            visited[curr] = true;
            for (int next : adj.get(curr)) {

                adj.get(next).remove(Integer.valueOf(curr));
                dfsPrune(next, adj, visited);
            }
        }

        static int findHeight(int curr, ArrayList<ArrayList<Integer> > adj,
                   int[] height)
        {
            if (height[curr] != -1)
                return height[curr];
            int temp = 0;
            for (int next : adj.get(curr)) {
                temp = Math.max(
                    temp, 1 + findHeight(next, adj, height));
            }
            return height[curr] = temp;
        }

        static int diameter(ArrayList<ArrayList<Integer> > adj)
        {
            int n = adj.size();
            boolean[] visited = new boolean[n];
            int[] height = new int[n];
            Arrays.fill(height, -1);
            dfsPrune(0, adj, visited);

            Arrays.fill(visited, false);
            findHeight(0, adj, height);

            int res = 0;
            for (int i = 0; i < n; i++) {
                int firstMax = -1, secondMax = -1;

                for (int next : adj.get(i)) {
                    int hVal = height[next];
                    if (hVal > firstMax) {
                        secondMax = firstMax;
                        firstMax = hVal;
                    }
                    else if (hVal > secondMax) {
                        secondMax = hVal;
                    }
                }
                if (firstMax != -1 && secondMax != -1)
                    res = Math.max(res,
                                   2 + firstMax + secondMax);
                else if (firstMax != -1)
                    res = Math.max(res, 1 + firstMax);
            }

            return res;
        }

        static void addEdge(ArrayList<ArrayList<Integer> > adj,
                            int u, int v)
        {
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

}