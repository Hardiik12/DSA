class Solution {
    private int[] parent;
    
    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
    
    private void union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);
        if (rootX != rootY) {
            parent[rootX] = rootY;
        }
    }
    
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        
        // Union indices connected by pairs
        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }
        
        // Group indices by component
        Map<Integer, List<Integer>> componentMap = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = find(i);
            componentMap.computeIfAbsent(root, k -> new ArrayList<>()).add(i);
        }
        
        char[] result = s.toCharArray();
        
        // For each component, sort characters and reassign
        for (List<Integer> indices : componentMap.values()) {
            List<Character> chars = new ArrayList<>();
            for (int idx : indices) {
                chars.add(s.charAt(idx));
            }
            Collections.sort(chars);
            Collections.sort(indices); // ensure indices are in sorted order
            
            for (int i = 0; i < indices.size(); i++) {
                result[indices.get(i)] = chars.get(i);
            }
        }
        
        return new String(result);
    }
}
