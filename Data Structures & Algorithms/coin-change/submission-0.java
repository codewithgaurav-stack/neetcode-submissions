
class Solution {
    public int coinChange(int[] coins, int amount) {
        if (amount == 0) {
            return 0;
        }

        int unreachable = amount + 1;
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, unreachable);
        dp[0] = 0;

        for (int x = 1; x <= amount; x++) {
            for (int coin : coins) {
                if (coin <= x && dp[x - coin] != unreachable) {
                    dp[x] = Math.min(dp[x], 1 + dp[x - coin]);
                }
            }
        }

        return dp[amount] == unreachable ? -1 : dp[amount];
    }
}