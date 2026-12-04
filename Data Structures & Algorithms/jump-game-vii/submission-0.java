class Solution {
    public boolean canReach(String s, int minJump, int maxJump) {
        int n = s.length();
        if (s.charAt(n - 1) != '0') {
            return false;
        }

        boolean[] dp = new boolean[n];
        dp[0] = true;

        // Number of reachable positions in the sliding window [i - maxJump, i - minJump]
        int reachableInWindow = 0;

        for (int i = 1; i < n; i++) {
            // Index (i - minJump) enters the valid jump-source window
            if (i >= minJump && dp[i - minJump]) {
                reachableInWindow++;
            }

            // Index (i - maxJump - 1) leaves the valid jump-source window
            if (i > maxJump && dp[i - maxJump - 1]) {
                reachableInWindow--;
            }

            dp[i] = (s.charAt(i) == '0') && (reachableInWindow > 0);
        }

        return dp[n - 1];
    }
}