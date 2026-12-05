class Solution {
    public int minDistance(String word1, String word2) {
        if (word1.length() < word2.length()) {
            String temp = word1;
            word1 = word2;
            word2 = temp;
        }

        int m = word1.length();
        int n = word2.length();

        int[] dp = new int[n + 1];
        for (int j = 0; j <= n; j++) {
            dp[j] = j;
        }

        for (int i = 1; i <= m; i++) {
            char c1 = word1.charAt(i - 1);
            int prevDiag = dp[0]; // dp[i - 1][j - 1]
            dp[0] = i;            // delete all i characters of word1 prefix

            for (int j = 1; j <= n; j++) {
                int tempAbove = dp[j]; // dp[i - 1][j] before overwrite

                if (c1 == word2.charAt(j - 1)) {
                    dp[j] = prevDiag;
                } else {
                    int insertOp = dp[j - 1];
                    int deleteOp = dp[j];
                    int replaceOp = prevDiag;
                    dp[j] = 1 + Math.min(replaceOp, Math.min(insertOp, deleteOp));
                }

                prevDiag = tempAbove;
            }
        }

        return dp[n];
    }
}