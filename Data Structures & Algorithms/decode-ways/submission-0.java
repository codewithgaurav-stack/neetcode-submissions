class Solution {
    public int numDecodings(String s) {
        if (s == null || s.isEmpty() || s.charAt(0) == '0') {
            return 0;
        }

        int prev2 = 1; // ways to decode empty prefix (length 0)
        int prev1 = 1; // ways to decode s[0..0] (length 1, non-zero)

        for (int i = 2; i <= s.length(); i++) {
            int current = 0;

            // Check 1-digit grouping: s[i - 1]
            char oneDigit = s.charAt(i - 1);
            if (oneDigit != '0') {
                current += prev1;
            }

            // Check 2-digit grouping: s[i - 2 .. i - 1]
            int twoDigits = (s.charAt(i - 2) - '0') * 10 + (oneDigit - '0');
            if (twoDigits >= 10 && twoDigits <= 26) {
                current += prev2;
            }

            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }
}