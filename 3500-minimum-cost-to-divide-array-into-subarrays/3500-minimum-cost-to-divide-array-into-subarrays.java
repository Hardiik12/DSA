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
        long[] prev = new long[n + 1];
        long[] curr = new long[n + 1];
        Arrays.fill(prev, INF);
        prev[0] = 0;
        
        long[] hullM = new long[n + 1];
        long[] hullB = new long[n + 1];
        long ans = INF;
        
        for (int t = 1; t <= n; t++) {
            Arrays.fill(curr, INF);
            int head = 0, tail = 0;
            long kt = (long) k * t;
            
            for (int i = t; i <= n; i++) {
                int j = i - 1;
                if (prev[j] < INF) {
                    long m = -prefixCost[j];
                    long b = prev[j];
                    
                    while (tail - head >= 2) {
                        long m1 = hullM[tail - 2], b1 = hullB[tail - 2];
                        long m2 = hullM[tail - 1], b2 = hullB[tail - 1];
                        if ((b - b1) * (m1 - m2) <= (b2 - b1) * (m1 - m)) {
                            tail--;
                        } else {
                            break;
                        }
                    }
                    hullM[tail] = m;
                    hullB[tail] = b;
                    tail++;
                }
                
                long x = prefixNums[i] + kt;
                
                while (tail - head >= 2) {
                    long v1 = hullM[head] * x + hullB[head];
                    long v2 = hullM[head + 1] * x + hullB[head + 1];
                    if (v2 <= v1) {
                        head++;
                    } else {
                        break;
                    }
                }
                
                curr[i] = x * prefixCost[i] + (hullM[head] * x + hullB[head]);
            }
            
            ans = Math.min(ans, curr[n]);
            
            long[] tmp = prev;
            prev = curr;
            curr = tmp;
        }
        
        return ans;
    }
}