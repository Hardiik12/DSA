class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Mark illumination from existing working bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Compute which positions are already visible
        boolean[] visible = new boolean[n];
        int active = 0;
        for (int i = 0; i < n; i++) {
            active += diff[i];
            visible[i] = active > 0;
        }

        // Greedily place additional bulbs
        int ans = 0;
        int i = 0;
        while (i < n) {
            if (visible[i]) {
                i++;
                continue;
            }

            // Place bulb at the rightmost position that still covers i
            int center = Math.min(n - 1, i + 1);
            int coveredUntil = Math.min(n - 1, center + 1);
            ans++;
            i = coveredUntil + 1;
        }

        return ans;
    }
}