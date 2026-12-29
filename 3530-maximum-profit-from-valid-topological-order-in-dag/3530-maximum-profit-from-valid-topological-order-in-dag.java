class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pred = new int[n];
        for (int[] e : edges) {
            pred[e[1]] |= 1 << e[0];
        }

        int full = (1 << n) - 1;
        int[] dp = new int[full + 1];
        java.util.Arrays.fill(dp, -1);
        dp[0] = 0;

        // Precompute score[v] * position for each position
        int[][] scorePos = new int[n + 1][n];
        for (int p = 1; p <= n; p++) {
            for (int v = 0; v < n; v++) {
                scorePos[p][v] = score[v] * p;
            }
        }

        int[] bit = new int[n];
        for (int i = 0; i < n; i++) bit[i] = 1 << i;

        // Note: stop at mask < full (no transitions needed from full mask)
        for (int mask = 0; mask < full; mask++) {
            int base = dp[mask];
            if (base == -1) continue;

            int p = Integer.bitCount(mask) + 1;
            int[] sp = scorePos[p];
            int rem = full ^ mask;

            while (rem != 0) {
                int v = Integer.numberOfTrailingZeros(rem);
                rem &= rem - 1;

                if ((pred[v] & mask) == pred[v]) {
                    int nextMask = mask | bit[v];
                    int cand = base + sp[v];
                    if (cand > dp[nextMask]) dp[nextMask] = cand;
                }
            }
        }

        return dp[full];
    }
}