class Solution {
    public int minimumBuckets(String hamsters) {
        char[] arr = hamsters.toCharArray();
        int n = arr.length;
        int buckets = 0;
        
        for (int i = 0; i < n; i++) {
            if (arr[i] == 'H') {
                // Check if already fed by a bucket on the left
                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }
                // Try to place a bucket on the right
                if (i + 1 < n && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    buckets++;
                } 
                // Otherwise, try to place a bucket on the left
                else if (i > 0 && arr[i - 1] == '.') {
                    arr[i - 1] = 'B';
                    buckets++;
                } 
                // If neither is possible, it's impossible
                else {
                    return -1;
                }
            }
        }
        
        return buckets;
    }
}