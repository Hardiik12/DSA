class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        
        // left[i] = length of longest non-decreasing subarray ending at i
        left[0] = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }
        
        // right[i] = length of longest non-decreasing subarray starting at i
        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }
        
        int ans = 0;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, left[i]);
            ans = Math.max(ans, right[i]);
        }
        
        // Try replacing each index i
        for (int i = 0; i < n; i++) {
            if (i == 0) {
                // Replace first element: can only extend to the right
                if (n > 1) {
                    ans = Math.max(ans, right[1] + 1);
                }
            } else if (i == n - 1) {
                // Replace last element: can only extend to the left
                ans = Math.max(ans, left[n - 2] + 1);
            } else {
                // Middle element: try to bridge left[i-1] and right[i+1]
                if (nums[i - 1] <= nums[i + 1]) {
                    ans = Math.max(ans, left[i - 1] + 1 + right[i + 1]);
                } else {
                    ans = Math.max(ans, Math.max(left[i - 1], right[i + 1]) + 1);
                }
            }
        }
        
        return ans;
    }
}