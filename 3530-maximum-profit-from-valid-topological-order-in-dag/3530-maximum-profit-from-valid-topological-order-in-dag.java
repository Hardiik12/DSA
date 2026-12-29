class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        // pred[v] = bitmask of all direct predecessors of node v
        int[] pred = new int[n];
        for (int[] e : edges) {
            pred[e[1]] |= 1 << e[0];
        }

        int totalMasks = 1 << n;
        int[] dp = new int[totalMasks];
        java.util.Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < totalMasks; mask++) {
            if (dp[mask] == -1) continue;

            int position = Integer.bitCount(mask) + 1;

            for (int v = 0; v < n; v++) {
                // v not yet processed, and all predecessors of v are already in mask
                if ((mask & (1 << v)) == 0 && (pred[v] & mask) == pred[v]) {
                    int nextMask = mask | (1 << v);
                    int candidate = dp[mask] + score[v] * position;
                    if (candidate > dp[nextMask]) {
                        dp[nextMask] = candidate;
                    }
                }
            }
        }

        return dp[totalMasks - 1];
    }
}