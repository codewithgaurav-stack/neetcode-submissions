class Solution {
    public int countSubstrings(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }

        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            // Odd-length palindromes centered at i
            count += countFromCenter(s, i, i);
            // Even-length palindromes centered between i and i + 1
            count += countFromCenter(s, i, i + 1);
        }

        return count;
    }

    private int countFromCenter(String s, int left, int right) {
        int palindromes = 0;
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            palindromes++;
            left--;
            right++;
        }
        return palindromes;
    }
}