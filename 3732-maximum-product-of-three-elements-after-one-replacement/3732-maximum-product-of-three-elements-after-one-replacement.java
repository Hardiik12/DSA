import java.util.*;

class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        
        long maxVal = 100000L;
        long minVal = -100000L;
        
        // Build base list: first 5 and last 5, avoiding overlap
        List<Long> baseList = new ArrayList<>();
        for (int i = 0; i < Math.min(5, n); i++) baseList.add((long) nums[i]);
        for (int i = Math.max(5, n - 5); i < n; i++) baseList.add((long) nums[i]);
        
        // Candidates: unique values in baseList
        Set<Long> candSet = new HashSet<>(baseList);
        
        long ans = Long.MIN_VALUE;
        
        // Base case: replace with same value (no effective change)
        // This is always valid since we can replace an element with itself.
        ans = Math.max(ans, (long)nums[n-1] * nums[n-2] * nums[n-3]);
        ans = Math.max(ans, (long)nums[0] * nums[1] * nums[n-1]);
        
        for (long cand : candSet) {
            for (long v : new long[]{maxVal, minVal}) {
                if (cand == v) continue;
                
                // Copy baseList, remove one instance of cand, add v
                List<Long> mod = new ArrayList<>(baseList);
                boolean removed = false;
                for (int i = 0; i < mod.size(); i++) {
                    if (mod.get(i) == cand) {
                        mod.remove(i);
                        removed = true;
                        break;
                    }
                }
                if (!removed) continue;
                mod.add(v);
                Collections.sort(mod);
                int sz = mod.size();
                if (sz < 3) continue;
                
                long p1 = mod.get(sz-1) * mod.get(sz-2) * mod.get(sz-3);
                long p2 = mod.get(0) * mod.get(1) * mod.get(sz-1);
                ans = Math.max(ans, Math.max(p1, p2));
            }
        }
        
        return ans;
    }
}