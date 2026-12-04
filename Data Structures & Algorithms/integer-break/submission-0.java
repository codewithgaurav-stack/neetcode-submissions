class Solution {
    public int integerBreak(int n) {
        if (n == 2) {
            return 1;
        }
        if (n == 3) {
            return 2;
        }

        int[] dp = new int[n + 1];
        dp[1] = 1;
        dp[2] = 2;
        dp[3] = 3;

        for (int x = 4; x <= n; x++) {
            int best = 0;
            for (int i = 1; i < x; i++) {
                int rightPart = Math.max(x - i, dp[x - i]);
                best = Math.max(best, i * rightPart);
            }
            dp[x] = best;
        }

        return dp[n];
    }
}