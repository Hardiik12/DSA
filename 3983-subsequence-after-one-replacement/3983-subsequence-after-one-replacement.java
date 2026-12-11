class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        
        // pref[i] = earliest index in t after matching s[0..i-1]
        int[] pref = new int[n + 1];
        pref[0] = 0;
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j == m) {
                pref[i + 1] = m + 1; // impossible
            } else {
                j++;
                pref[i + 1] = j;
            }
        }
        
        if (pref[n] <= m) return true; // matched without changes
        
        // suff[i] = latest index in t where s[i..n-1] can start
        int[] suff = new int[n + 1];
        suff[n] = m; // empty suffix starts at m
        int limit = m;
        for (int i = n - 1; i >= 0; i--) {
            int pos = limit - 1;
            while (pos >= 0 && t.charAt(pos) != s.charAt(i)) {
                pos--;
            }
            if (pos < 0) {
                suff[i] = -1;
                limit = 0;
            } else {
                suff[i] = pos;
                limit = pos;
            }
        }
        
        // Try replacing each character in s
        for (int i = 0; i < n; i++) {
            if (pref[i] > m) continue; // prefix impossible
            if (suff[i + 1] < 0) continue; // suffix impossible
            // Need at least one character in t between pref[i] and suff[i+1]
            if (pref[i] < suff[i + 1]) {
                return true;
            }
        }
        
        return false;
    }
}