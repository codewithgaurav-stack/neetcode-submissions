class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;

        if (obstacleGrid[0][0] == 1 || obstacleGrid[m - 1][n - 1] == 1) {
            return 0;
        }

        int[] dp = new int[n];
        dp[0] = 1;

        // Initialize first row
        for (int c = 1; c < n; c++) {
            dp[c] = (obstacleGrid[0][c] == 1) ? 0 : dp[c - 1];
        }

        // Process remaining rows
        for (int r = 1; r < m; r++) {
            if (obstacleGrid[r][0] == 1) {
                dp[0] = 0;
            }
            for (int c = 1; c < n; c++) {
                if (obstacleGrid[r][c] == 1) {
                    dp[c] = 0;
                } else {
                    dp[c] += dp[c - 1];
                }
            }
        }

        return dp[n - 1];
    }
}