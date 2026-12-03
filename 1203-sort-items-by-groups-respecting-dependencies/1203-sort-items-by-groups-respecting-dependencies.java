import java.util.*;

class Solution {
    // Perform Topological Sorting using Kahn's Algorithm (BFS)
    public List<Integer> topoSort(List<List<Integer>> adj, int[] indegree) {

        int n = adj.size();
        Queue<Integer> q = new ArrayDeque<>();
        List<Integer> order = new ArrayList<>();

        // Create a copy to avoid modifying the original indegree array
        indegree = indegree.clone();

        // Push all nodes having zero indegree into the queue
        for(int i = 0; i < n; i++){
            if(indegree[i] == 0){
                q.offer(i);
            }
        }

        while(!q.isEmpty()){
            int curr = q.poll();

            order.add(curr);

            // Remove outgoing edges from the current node
            for(int neighbour : adj.get(curr)){
                indegree[neighbour]--;

                if(indegree[neighbour] == 0){
                    q.offer(neighbour);
                }
            }
        }

        // If all nodes are not processed, the graph contains a cycle
        if(order.size() != n){
            return new ArrayList<>();
        }

        return order;
    }

    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {
        for(int i = 0; i < n; i++){
            if(group[i] == -1){
                group[i] = m++;
            }
        }
        List<List<Integer>> itemAdj = new ArrayList<>();
        int[] itemIndegree = new int[n];

        for(int i = 0; i < n; i++){
            itemAdj.add(new ArrayList<>());
        }
        List<List<Integer>> groupAdj = new ArrayList<>();
        int[] groupIndegree = new int[m];

        for(int g = 0; g < m; g++){
            groupAdj.add(new ArrayList<>());
        }
        for(int item = 0; item < n; item++){

            for(int prevItem : beforeItems.get(item)){
                itemAdj.get(prevItem).add(item);
                itemIndegree[item]++;

                int prevGroup = group[prevItem];
                int currGroup = group[item];
                if(prevGroup != currGroup){
                    groupAdj.get(prevGroup).add(currGroup);
                }
            }
        }
        for(int g = 0; g < m; g++){
            List<Integer> neighbours = groupAdj.get(g);

            Collections.sort(neighbours);

            List<Integer> uniqueNeighbours = new ArrayList<>();

            for(int nextGroup : neighbours){
                if(uniqueNeighbours.isEmpty() ||
                   uniqueNeighbours.get(uniqueNeighbours.size() - 1) != nextGroup){
                    uniqueNeighbours.add(nextGroup);
                }
            }

            groupAdj.set(g, uniqueNeighbours);
        }
        for(int g = 0; g < m; g++){
            for(int nextGroup : groupAdj.get(g)){
                groupIndegree[nextGroup]++;
            }
        }
        List<Integer> groupOrder = topoSort(groupAdj, groupIndegree);
        if(groupOrder.isEmpty()){
            return new int[0];
        }

        List<Integer> itemOrder = topoSort(itemAdj, itemIndegree);
        if(itemOrder.isEmpty()){
            return new int[0];
        }
        List<List<Integer>> groupItems = new ArrayList<>();

        for(int g = 0; g < m; g++){
            groupItems.add(new ArrayList<>());
        }

        for(int item : itemOrder){
            groupItems.get(group[item]).add(item);
        }
        int[] ans = new int[n];
        int index = 0;

        for(int g : groupOrder){
            for(int item : groupItems.get(g)){
                ans[index++] = item;
            }
        }

        return ans;
    }
}