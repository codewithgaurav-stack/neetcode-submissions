class Solution {
    public boolean isMatch(String s, String p) {
        int m = s.length();
        int n = p.length();

        boolean[] dp = new boolean[n + 1];
        dp[0] = true;

        // Empty string s (i = 0) against pattern prefixes like "a*b*"
        for (int j = 2; j <= n; j++) {
            if (p.charAt(j - 1) == '*') {
                dp[j] = dp[j - 2];
            }
        }

        for (int i = 1; i <= m; i++) {
            char sc = s.charAt(i - 1);
            boolean prevDiag = dp[0]; // dp[i - 1][0]
            dp[0] = false;            // non-empty s never matches empty pattern

            for (int j = 1; j <= n; j++) {
                boolean tempAbove = dp[j]; // dp[i - 1][j] before overwrite
                char pc = p.charAt(j - 1);

                if (pc == '*') {
                    // 0 occurrences: dp[i][j - 2] (already in dp[j - 2] for current i)
                    boolean zeroOrMore = dp[j - 2];

                    // 1+ occurrences: consumes sc if preceding pattern char matches
                    char prevPatternChar = p.charAt(j - 2);
                    boolean charMatches = (prevPatternChar == '.' || prevPatternChar == sc);
                    if (charMatches && tempAbove) {
                        zeroOrMore = true;
                    }
                    dp[j] = zeroOrMore;
                } else {
                    boolean charMatches = (pc == '.' || pc == sc);
                    dp[j] = charMatches && prevDiag;
                }

                prevDiag = tempAbove;
            }
        }

        return dp[n];
    }
}