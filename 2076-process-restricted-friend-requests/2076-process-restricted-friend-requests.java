class Solution {
    int[] parent;
    
    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
    
    public void union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);
        if (rootX != rootY) {
            parent[rootX] = rootY;
        }
    }
    
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        
        boolean[] result = new boolean[requests.length];
        
        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];
            
            int rootU = find(u);
            int rootV = find(v);
            
            if (rootU == rootV) {
                result[i] = true;
                continue;
            }
            
            boolean valid = true;
            for (int[] res : restrictions) {
                int x = res[0];
                int y = res[1];
                int rootX = find(x);
                int rootY = find(y);
                
                // If x and y would end up in the same component after merging
                if ((rootX == rootU && rootY == rootV) || (rootX == rootV && rootY == rootU)) {
                    valid = false;
                    break;
                }
            }
            
            if (valid) {
                result[i] = true;
                union(u, v);
            } else {
                result[i] = false;
            }
        }
        
        return result;
    }
}