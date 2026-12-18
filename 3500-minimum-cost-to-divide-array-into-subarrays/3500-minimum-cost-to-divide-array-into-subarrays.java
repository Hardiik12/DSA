import java.util.*;

class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }
        
        long INF = Long.MAX_VALUE / 4;
        long[][] dp = new long[n + 1][n + 1];
        for (long[] row : dp) Arrays.fill(row, INF);
        dp[0][0] = 0;
        
        for (int t = 1; t <= n; t++) {
            // Deque of lines {m, b} where m = -prefixCost[j], b = dp[t-1][j]
            Deque<long[]> hull = new ArrayDeque<>();
            
            for (int i = t; i <= n; i++) {
                int j = i - 1;
                if (dp[t - 1][j] < INF) {
                    long m = -prefixCost[j];
                    long b = dp[t - 1][j];
                    
                    // Add line to hull, maintaining convexity
                    while (hull.size() >= 2) {
                        long[] l2 = hull.pollLast();
                        long[] l1 = hull.peekLast();
                        if ((b - l1[1]) * (l1[0] - l2[0]) <= (l2[1] - l1[1]) * (l1[0] - m)) {
                            continue;
                        } else {
                            hull.addLast(l2);
                            break;
                        }
                    }
                    hull.addLast(new long[]{m, b});
                }
                
                long x = prefixNums[i] + (long) k * t;
                
                // Query, removing lines that are no longer optimal
                while (hull.size() >= 2) {
                    long[] l1 = hull.pollFirst();
                    long[] l2 = hull.peekFirst();
                    if (l2[0] * x + l2[1] <= l1[0] * x + l1[1]) {
                        continue;
                    } else {
                        hull.addFirst(l1);
                        break;
                    }
                }
                
                long[] best = hull.peekFirst();
                dp[t][i] = x * prefixCost[i] + (best[0] * x + best[1]);
            }
        }
        
        long ans = INF;
        for (int t = 1; t <= n; t++) {
            ans = Math.min(ans, dp[t][n]);
        }
        return ans;
    }
}