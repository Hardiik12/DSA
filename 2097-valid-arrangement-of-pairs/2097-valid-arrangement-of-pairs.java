import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, List<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> inDegree = new HashMap<>();
        Map<Integer, Integer> outDegree = new HashMap<>();
        
        for (int i = 0; i < pairs.length; i++) {
            int u = pairs[i][0];
            int v = pairs[i][1];
            adj.computeIfAbsent(u, k -> new ArrayList<>()).add(i);
            outDegree.put(u, outDegree.getOrDefault(u, 0) + 1);
            inDegree.put(v, inDegree.getOrDefault(v, 0) + 1);
        }
        
        int startNode = pairs[0][0];
        for (int node : adj.keySet()) {
            int out = outDegree.getOrDefault(node, 0);
            int in = inDegree.getOrDefault(node, 0);
            if (out - in == 1) {
                startNode = node;
                break;
            }
        }
        
        // Stack stores {currentNode, edgeIndexThatLedHere}
        Deque<int[]> stack = new ArrayDeque<>();
        stack.push(new int[]{startNode, -1});
        
        Map<Integer, Integer> edgeIndex = new HashMap<>();
        LinkedList<Integer> path = new LinkedList<>();
        
        while (!stack.isEmpty()) {
            int[] top = stack.peek();
            int u = top[0];
            int leadingEdge = top[1];
            
            List<Integer> edges = adj.get(u);
            int idx = edgeIndex.getOrDefault(u, 0);
            
            if (edges != null && idx < edges.size()) {
                int edgeIdx = edges.get(idx);
                edgeIndex.put(u, idx + 1);
                int v = pairs[edgeIdx][1];
                stack.push(new int[]{v, edgeIdx});
            } else {
                stack.pop();
                if (leadingEdge != -1) {
                    path.addFirst(leadingEdge);
                }
            }
        }
        
        int[][] result = new int[pairs.length][2];
        int i = 0;
        for (int pairIdx : path) {
            result[i++] = pairs[pairIdx];
        }
        
        return result;
    }
}