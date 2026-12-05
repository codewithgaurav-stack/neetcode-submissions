class Solution {
    public int lastStoneWeightII(int[] stones) {
        int total = 0;
        for (int w : stones) {
            total += w;
        }

        int target = total / 2;
        boolean[] dp = new boolean[target + 1];
        dp[0] = true;

        int maxAchievable = 0;

        for (int w : stones) {
            for (int s = target; s >= w; s--) {
                if (dp[s - w]) {
                    dp[s] = true;
                    if (s > maxAchievable) {
                        maxAchievable = s;
                    }
                }
            }
        }

        return total - 2 * maxAchievable;
    }
}