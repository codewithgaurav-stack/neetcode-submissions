class Solution {
    public boolean isAlienSorted(String[] words, String order) {
        int[] rank = new int[26];
        for (int i = 0; i < order.length(); i++) {
            rank[order.charAt(i) - 'a'] = i;
        }

        for (int i = 0; i < words.length - 1; i++) {
            String first = words[i];
            String second = words[i + 1];
            int minLen = Math.min(first.length(), second.length());
            boolean foundDifference = false;

            for (int j = 0; j < minLen; j++) {
                char c1 = first.charAt(j);
                char c2 = second.charAt(j);
                if (c1 != c2) {
                    if (rank[c1 - 'a'] > rank[c2 - 'a']) {
                        return false;
                    }
                    foundDifference = true;
                    break;
                }
            }

            // Prefix case: e.g., "apple" before "app" is invalid
            if (!foundDifference && first.length() > second.length()) {
                return false;
            }
        }

        return true;
    }
}