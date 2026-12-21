class Solution {
    private String s1, s2;
    private int n1, n2;
    private Set<Long> memo;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.n1 = s1.length();
        this.n2 = s2.length();
        this.memo = new HashSet<>();
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        // Both strings consumed: valid only if no pending length difference
        if (i == n1 && j == n2) return diff == 0;
        // If s1 is exhausted, we must have pending length from s1 (diff > 0)
        if (i == n1 && diff <= 0) return false;
        // If s2 is exhausted, we must have pending length from s2 (diff < 0)
        if (j == n2 && diff >= 0) return false;

        long key = ((long) i << 40) | ((long) j << 20) | (diff + 100000);
        if (memo.contains(key)) return false;

        boolean res = false;

        if (diff > 0) {
            // s1 has pending length; consume from s2
            char c2 = s2.charAt(j);
            if (Character.isDigit(c2)) {
                int num = 0;
                for (int k = j; k < n2 && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                    num = num * 10 + (s2.charAt(k) - '0');
                    if (dfs(i, k + 1, diff - num)) { res = true; break; }
                }
            } else {
                res = dfs(i, j + 1, diff - 1);
            }
        } else if (diff < 0) {
            // s2 has pending length; consume from s1
            char c1 = s1.charAt(i);
            if (Character.isDigit(c1)) {
                int num = 0;
                for (int k = i; k < n1 && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                    num = num * 10 + (s1.charAt(k) - '0');
                    if (dfs(k + 1, j, diff + num)) { res = true; break; }
                }
            } else {
                res = dfs(i + 1, j, diff + 1);
            }
        } else {
            // diff == 0: must match letters or start a new pending length
            char c1 = s1.charAt(i);
            char c2 = s2.charAt(j);
            boolean isD1 = Character.isDigit(c1);
            boolean isD2 = Character.isDigit(c2);
            if (!isD1 && !isD2) {
                if (c1 == c2) res = dfs(i + 1, j + 1, 0);
            } else if (isD1) {
                int num = 0;
                for (int k = i; k < n1 && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                    num = num * 10 + (s1.charAt(k) - '0');
                    if (dfs(k + 1, j, num)) { res = true; break; }
                }
            } else { // isD2
                int num = 0;
                for (int k = j; k < n2 && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                    num = num * 10 + (s2.charAt(k) - '0');
                    if (dfs(i, k + 1, -num)) { res = true; break; }
                }
            }
        }

        if (!res) memo.add(key);
        return res;
    }
}