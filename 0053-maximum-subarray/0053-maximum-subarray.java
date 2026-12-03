class Solution {
    public int maxSubArray(int[] nums) {
        // Initialize with the first element: subarray must be nonempty.
        int currentSum = nums[0];
        int maxSum = nums[0];

        // Process each remaining element once.
        for (int i = 1; i < nums.length; i++) {
            // Start fresh or extend the previous subarray.
            currentSum = Math.max(nums[i], currentSum + nums[i]);

            // Record the best sum seen so far.
            maxSum = Math.max(maxSum, currentSum);
        }

        // Return the largest contiguous subarray sum.
        return maxSum;
    }
}
