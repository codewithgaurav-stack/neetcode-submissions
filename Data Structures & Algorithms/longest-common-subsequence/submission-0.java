class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        // Ensure text2 is the shorter string to minimize 1D DP array space
        if (text1.length() < text2.length()) {
            String temp = text1;
            text1 = text2;
            text2 = temp;
        }

        int m = text1.length();
        int n = text2.length();
        int[] dp = new int[n + 1];

        for (int i = 1; i <= m; i++) {
            char c1 = text1.charAt(i - 1);
            int prevDiag = 0; // dp[i - 1][j - 1]

            for (int j = 1; j <= n; j++) {
                int tempAbove = dp[j]; // dp[i - 1][j] before overwrite

                if (c1 == text2.charAt(j - 1)) {
                    dp[j] = 1 + prevDiag;
                } else {
                    dp[j] = Math.max(dp[j], dp[j - 1]);
                }

                prevDiag = tempAbove;
            }
        }

        return dp[n];
    }
}