class Solution {
    public int numSquares(int n) {
        int[] dp = new int[n + 1];
        dp[0] = 0;

        for (int x = 1; x <= n; x++) {
            dp[x] = x; // worst case: x ones (1 + 1 + ... + 1)
            for (int k = 1; k * k <= x; k++) {
                int sq = k * k;
                dp[x] = Math.min(dp[x], 1 + dp[x - sq]);
            }
        }

        return dp[n];
    }
}