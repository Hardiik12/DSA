class Solution {
    public long subArrayRanges(int[] nums) {
        return sumOfMax(nums) - sumOfMin(nums);
    }
    
    private long sumOfMax(int[] nums) {
        int n = nums.length;
        int[] prevGreater = new int[n]; // previous strictly greater
        int[] nextGreaterEq = new int[n]; // next greater or equal
        Deque<Integer> stack = new ArrayDeque<>();
        
        // Previous strictly greater
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && nums[stack.peek()] <= nums[i]) {
                stack.pop();
            }
            prevGreater[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }
        
        stack.clear();
        
        // Next greater or equal
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && nums[stack.peek()] < nums[i]) {
                stack.pop();
            }
            nextGreaterEq[i] = stack.isEmpty() ? n : stack.peek();
            stack.push(i);
        }
        
        long sum = 0;
        for (int i = 0; i < n; i++) {
            long count = (long)(i - prevGreater[i]) * (nextGreaterEq[i] - i);
            sum += count * nums[i];
        }
        return sum;
    }
    
    private long sumOfMin(int[] nums) {
        int n = nums.length;
        int[] prevSmaller = new int[n]; // previous strictly smaller
        int[] nextSmallerEq = new int[n]; // next smaller or equal
        Deque<Integer> stack = new ArrayDeque<>();
        
        // Previous strictly smaller
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && nums[stack.peek()] >= nums[i]) {
                stack.pop();
            }
            prevSmaller[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }
        
        stack.clear();
        
        // Next smaller or equal
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && nums[stack.peek()] > nums[i]) {
                stack.pop();
            }
            nextSmallerEq[i] = stack.isEmpty() ? n : stack.peek();
            stack.push(i);
        }
        
        long sum = 0;
        for (int i = 0; i < n; i++) {
            long count = (long)(i - prevSmaller[i]) * (nextSmallerEq[i] - i);
            sum += count * nums[i];
        }
        return sum;
    }
}