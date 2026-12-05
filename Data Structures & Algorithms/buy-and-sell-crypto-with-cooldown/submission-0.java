class Solution {
    public int maxProfit(int[] prices) {
        if (prices == null || prices.length < 2) {
            return 0;
        }

        int hold = -prices[0]; // bought on day 0
        int sold = 0;          // cannot have sold on day 0
        int rest = 0;          // resting on day 0

        for (int i = 1; i < prices.length; i++) {
            int price = prices[i];
            int nextHold = Math.max(hold, rest - price);
            int nextSold = hold + price;
            int nextRest = Math.max(rest, sold);

            hold = nextHold;
            sold = nextSold;
            rest = nextRest;
        }

        return Math.max(sold, rest);
    }
}