class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        // Map to store the current index of each number in nums
        Map<Integer, Integer> indexMap = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            indexMap.put(nums[i], i);
        }
        
        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];
            
            // Get the index of the old value
            int idx = indexMap.get(oldVal);
            
            // Update the array
            nums[idx] = newVal;
            
            // Update the map
            indexMap.remove(oldVal);
            indexMap.put(newVal, idx);
        }
        
        return nums;
    }
}