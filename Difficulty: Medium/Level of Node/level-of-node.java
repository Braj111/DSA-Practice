class Solution {
    public int nodeLevel(ArrayList<ArrayList<Integer>> adj, int x) {
        // code here
        int V = adj.size();

                int[] level = new int[V];
                Arrays.fill(level, -1);

                Queue<Integer> q = new LinkedList<>();

                q.add(0);
                level[0] = 0;

                while (!q.isEmpty()) {
                    int curr = q.poll();

                    for (int neighbor : adj.get(curr)) {

                        if (level[neighbor] == -1) {
                            level[neighbor] = level[curr] + 1;
                            q.add(neighbor);
                        }
                    }
                }
                return level[x];
    }
}