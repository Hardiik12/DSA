import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // Assign new group IDs for ungrouped items
        int[] gid = new int[n];
        int nextGroupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                gid[i] = nextGroupId++;
            } else {
                gid[i] = group[i];
            }
        }
        int totalGroups = nextGroupId;
        
        // Build item-level graph
        List<Integer>[] itemGraph = new ArrayList[n];
        int[] itemInDegree = new int[n];
        for (int i = 0; i < n; i++) itemGraph[i] = new ArrayList<>();
        
        // Build group-level graph
        List<Integer>[] groupGraph = new ArrayList[totalGroups];
        int[] groupInDegree = new int[totalGroups];
        for (int i = 0; i < totalGroups; i++) groupGraph[i] = new ArrayList<>();
        
        for (int v = 0; v < n; v++) {
            for (int u : beforeItems.get(v)) {
                itemGraph[u].add(v);
                itemInDegree[v]++;
                
                int gu = gid[u];
                int gv = gid[v];
                if (gu != gv) {
                    groupGraph[gu].add(gv);
                    groupInDegree[gv]++;
                }
            }
        }
        
        // Topological sort groups
        int[] groupOrder = topoSort(totalGroups, groupGraph, groupInDegree);
        if (groupOrder == null) return new int[0];
        
        // For each group, topologically sort items within it
        List<Integer> result = new ArrayList<>();
        
        // Group items by their group ID
        List<Integer>[] itemsInGroup = new ArrayList[totalGroups];
        for (int i = 0; i < totalGroups; i++) itemsInGroup[i] = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            itemsInGroup[gid[i]].add(i);
        }
        
        for (int g : groupOrder) {
            List<Integer> items = itemsInGroup[g];
            if (items.isEmpty()) continue;
            
            // Build subgraph for items in this group
            // We only consider edges between items in this group
            Map<Integer, List<Integer>> subGraph = new HashMap<>();
            Map<Integer, Integer> subInDegree = new HashMap<>();
            for (int item : items) {
                subGraph.put(item, new ArrayList<>());
                subInDegree.put(item, 0);
            }
            
            for (int v : items) {
                for (int u : beforeItems.get(v)) {
                    if (gid[u] == g) {
                        subGraph.get(u).add(v);
                        subInDegree.put(v, subInDegree.get(v) + 1);
                    }
                }
            }
            
            // Kahn's algorithm on subgraph
            Queue<Integer> queue = new LinkedList<>();
            for (int item : items) {
                if (subInDegree.get(item) == 0) queue.offer(item);
            }
            
            List<Integer> sortedItems = new ArrayList<>();
            while (!queue.isEmpty()) {
                int u = queue.poll();
                sortedItems.add(u);
                for (int v : subGraph.get(u)) {
                    subInDegree.put(v, subInDegree.get(v) - 1);
                    if (subInDegree.get(v) == 0) queue.offer(v);
                }
            }
            
            if (sortedItems.size() != items.size()) {
                return new int[0]; // cycle within group
            }
            
            result.addAll(sortedItems);
        }
        
        // Convert to int array
        int[] ans = new int[n];
        for (int i = 0; i < n; i++) ans[i] = result.get(i);
        return ans;
    }
    
    private int[] topoSort(int n, List<Integer>[] graph, int[] inDegree) {
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (inDegree[i] == 0) queue.offer(i);
        }
        
        int[] order = new int[n];
        int idx = 0;
        while (!queue.isEmpty()) {
            int u = queue.poll();
            order[idx++] = u;
            for (int v : graph[u]) {
                inDegree[v]--;
                if (inDegree[v] == 0) queue.offer(v);
            }
        }
        
        if (idx != n) return null;
        return order;
    }
}