class Solution {
    public int maxCoins(int[] nums) {
        int n = nums.length;
        int[] vals = new int[n + 2];
        vals[0] = 1;
        vals[n + 1] = 1;
        for (int i = 0; i < n; i++) {
            vals[i + 1] = nums[i];
        }

        // dp[left][right] = max coins from bursting balloons strictly inside (left, right)
        int[][] dp = new int[n + 2][n + 2];

        // gap = right - left; need at least one balloon inside, so gap >= 2
        for (int gap = 2; gap <= n + 1; gap++) {
            for (int left = 0; left + gap <= n + 1; left++) {
                int right = left + gap;
                int best = 0;

                for (int k = left + 1; k < right; k++) {
                    int gain = vals[left] * vals[k] * vals[right]
                             + dp[left][k]
                             + dp[k][right];
                    if (gain > best) {
                        best = gain;
                    }
                }

                dp[left][right] = best;
            }
        }

        return dp[0][n + 1];
    }
}