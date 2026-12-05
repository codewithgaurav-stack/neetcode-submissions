class Solution {
    private static final int[] DIRS = {-1, 0, 1, 0, -1};

    public int longestIncreasingPath(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return 0;
        }

        int m = matrix.length;
        int n = matrix[0].length;
        int[][] dp = new int[m][n];
        int maxLen = 1;

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                maxLen = Math.max(maxLen, dfs(matrix, r, c, m, n, dp));
            }
        }

        return maxLen;
    }

    private int dfs(int[][] matrix, int r, int c, int m, int n, int[][] dp) {
        if (dp[r][c] != 0) {
            return dp[r][c];
        }

        int best = 1; // path of length 1: just cell (r, c)
        int val = matrix[r][c];

        for (int d = 0; d < 4; d++) {
            int nr = r + DIRS[d];
            int nc = c + DIRS[d + 1];

            if (nr >= 0 && nr < m && nc >= 0 && nc < n && matrix[nr][nc] > val) {
                best = Math.max(best, 1 + dfs(matrix, nr, nc, m, n, dp));
            }
        }

        dp[r][c] = best;
        return best;
    }
}