class Solution {
    public String stoneGameIII(int[] stoneValue) {
        int n = stoneValue.length;
        // dp1 = dp[i + 1], dp2 = dp[i + 2], dp3 = dp[i + 3]
        int dp1 = 0, dp2 = 0, dp3 = 0;

        for (int i = n - 1; i >= 0; i--) {
            int best = Integer.MIN_VALUE;
            int sum = 0;

            for (int k = 1; k <= 3 && i + k <= n; k++) {
                sum += stoneValue[i + k - 1];
                int opponentAdvantage = (k == 1) ? dp1 : (k == 2) ? dp2 : dp3;
                best = Math.max(best, sum - opponentAdvantage);
            }

            dp3 = dp2;
            dp2 = dp1;
            dp1 = best;
        }

        if (dp1 > 0) {
            return "Alice";
        } else if (dp1 < 0) {
            return "Bob";
        } else {
            return "Tie";
        }
    }
}