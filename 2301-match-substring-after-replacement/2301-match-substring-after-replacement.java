class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        
        // reachable[c][d] = true if we can replace c with d directly (at most one replacement)
        boolean[][] reachable = new boolean[128][128];
        for (int i = 0; i < 128; i++) {
            reachable[i][i] = true; // a character can always stay as itself
        }
        
        for (char[] mapping : mappings) {
            reachable[mapping[0]][mapping[1]] = true;
        }
        
        // Check all possible alignments of sub within s
        for (int i = 0; i <= n - m; i++) {
            boolean match = true;
            for (int j = 0; j < m; j++) {
                char c1 = s.charAt(i + j);
                char c2 = sub.charAt(j);
                if (!reachable[c2][c1]) {
                    match = false;
                    break;
                }
            }
            if (match) {
                return true;
            }
        }
        
        return false;
    }
}