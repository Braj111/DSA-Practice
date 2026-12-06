class Solution {
    public static ArrayList<ArrayList<Integer> >
        findAncestors(ArrayList<ArrayList<Integer> > adj)
        {
            int n = adj.size();

            ArrayList<HashSet<Integer> > ancestors = new ArrayList<>();
            int[] inDeg = new int[n];
            Queue<Integer> q = new LinkedList<>();

            for (int i = 0; i < n; i++)
                ancestors.add(new HashSet<>());
            for (int u = 0; u < n; u++) {
                for (int v : adj.get(u)) {
                    inDeg[v]++;
                }
            }
            for (int i = 0; i < n; i++) {
                if (inDeg[i] == 0)
                    q.add(i);
            }

            int count = 0;

            while (!q.isEmpty()) {
                int cur = q.poll();
                count++;

                for (int desc : adj.get(cur)) {
                    for (int anc : ancestors.get(cur)) {
                        ancestors.get(desc).add(anc);
                    }

                    ancestors.get(desc).add(cur);

                    if (--inDeg[desc] == 0)
                        q.add(desc);
                }
            }

            if (count != n)
                return new ArrayList<>();

            ArrayList<ArrayList<Integer> > result = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                ArrayList<Integer> list
                    = new ArrayList<>(ancestors.get(i));
                Collections.sort(list);
                result.add(list);
            }

            return result;
        }

}