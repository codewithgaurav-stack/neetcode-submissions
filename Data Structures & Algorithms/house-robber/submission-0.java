class Solution {
    public int rob(int[] nums) {
        int prev2 = 0; // max loot up to house (i - 2)
        int prev1 = 0; // max loot up to house (i - 1)

        for (int money : nums) {
            int current = Math.max(prev1, money + prev2);
            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }
}