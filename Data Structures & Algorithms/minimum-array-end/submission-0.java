class Solution {
    public long minEnd(int n, int x) {
        long result = x;
        long remaining = n - 1L;
        long bit = 1L;

        while (remaining > 0) {
            if ((x & bit) == 0) {
                if ((remaining & 1L) != 0) {
                    result |= bit;
                }
                remaining >>= 1;
            }
            bit <<= 1;
        }

        return result;
    }
}