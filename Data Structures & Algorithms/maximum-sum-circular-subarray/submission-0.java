class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int totalSum = 0;

        int currentMax = 0;
        int maxKadane = Integer.MIN_VALUE;

        int currentMin = 0;
        int minKadane = Integer.MAX_VALUE;

        for (int num : nums) {
            totalSum += num;

            currentMax = Math.max(num, currentMax + num);
            maxKadane = Math.max(maxKadane, currentMax);

            currentMin = Math.min(num, currentMin + num);
            minKadane = Math.min(minKadane, currentMin);
        }

        // If all elements are negative, totalSum - minKadane would be 0 (empty subarray),
        // so return the largest (least negative) single element maxKadane.
        if (maxKadane < 0) {
            return maxKadane;
        }

        return Math.max(maxKadane, totalSum - minKadane);
    }
}