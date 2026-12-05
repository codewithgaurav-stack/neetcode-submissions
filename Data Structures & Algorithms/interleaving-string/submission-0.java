class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        int m = s1.length();
        int n = s2.length();

        if (m + n != s3.length()) {
            return false;
        }

        // Ensure s2 is shorter to minimize 1D array size
        if (m < n) {
            return isInterleave(s2, s1, s3);
        }

        boolean[] dp = new boolean[n + 1];

        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= n; j++) {
                if (i == 0 && j == 0) {
                    dp[0] = true;
                } else if (i == 0) {
                    dp[j] = dp[j - 1] && s2.charAt(j - 1) == s3.charAt(j - 1);
                } else if (j == 0) {
                    dp[0] = dp[0] && s1.charAt(i - 1) == s3.charAt(i - 1);
                } else {
                    char target = s3.charAt(i + j - 1);
                    boolean fromS1 = dp[j] && s1.charAt(i - 1) == target;
                    boolean fromS2 = dp[j - 1] && s2.charAt(j - 1) == target;
                    dp[j] = fromS1 || fromS2;
                }
            }
        }

        return dp[n];
    }
}