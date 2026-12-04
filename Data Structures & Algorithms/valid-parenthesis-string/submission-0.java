class Solution {
    public boolean checkValidString(String s) {
        int minOpen = 0; // minimum possible unmatched '(' count (treating '*' as ')' or "")
        int maxOpen = 0; // maximum possible unmatched '(' count (treating '*' as '(')

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                minOpen++;
                maxOpen++;
            } else if (c == ')') {
                minOpen--;
                maxOpen--;
            } else { // c == '*'
                minOpen--;
                maxOpen++;
            }

            // Even treating every '*' as '(' cannot match the ')' seen so far
            if (maxOpen < 0) {
                return false;
            }

            // Unmatched open count cannot stay negative when '*' acts as empty ""
            if (minOpen < 0) {
                minOpen = 0;
            }
        }

        return minOpen == 0;
    }
}