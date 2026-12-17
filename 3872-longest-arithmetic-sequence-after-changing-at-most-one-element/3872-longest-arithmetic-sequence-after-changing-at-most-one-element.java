class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;
        
        int[] left = new int[n];
        int[] right = new int[n];
        
        left[0] = 1;
        left[1] = 2;
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
        }
        
        right[n - 1] = 1;
        right[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }
        
        int ans = 0;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, left[i]);
            ans = Math.max(ans, right[i]);
        }
        
        for (int i = 0; i < n; i++) {
            // Extend left
            if (i > 0) ans = Math.max(ans, left[i - 1] + 1);
            // Extend right
            if (i < n - 1) ans = Math.max(ans, right[i + 1] + 1);
            
            // Bridge
            if (i > 0 && i < n - 1) {
                int dL = (i >= 2) ? nums[i - 1] - nums[i - 2] : 0;
                int dR = (i <= n - 3) ? nums[i + 2] - nums[i + 1] : 0;
                
                // Both sides with differences
                if (i >= 2 && i <= n - 3) {
                    if (dL == dR && nums[i + 1] - nums[i - 1] == 2 * dL) {
                        ans = Math.max(ans, left[i - 1] + 1 + right[i + 1]);
                    }
                }
                // Left side single, right side difference
                if (i <= n - 3) {
                    if (nums[i + 1] - nums[i - 1] == 2 * dR) {
                        ans = Math.max(ans, 2 + right[i + 1]);
                    }
                }
                // Right side single, left side difference
                if (i >= 2) {
                    if (nums[i + 1] - nums[i - 1] == 2 * dL) {
                        ans = Math.max(ans, left[i - 1] + 2);
                    }
                }
                // Both single
                if ((nums[i - 1] + nums[i + 1]) % 2 == 0) {
                    ans = Math.max(ans, 3);
                }
            }
        }
        
        return ans;
    }
}