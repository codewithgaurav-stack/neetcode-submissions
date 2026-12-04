

class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        final int INF = Integer.MAX_VALUE;
        int[] prices = new int[n];
        Arrays.fill(prices, INF);
        prices[src] = 0;

        for (int step = 0; step <= k; step++) {
            int[] temp = Arrays.copyOf(prices, n);
            boolean updated = false;

            for (int[] flight : flights) {
                int from = flight[0];
                int to = flight[1];
                int cost = flight[2];

                if (prices[from] != INF && prices[from] + cost < temp[to]) {
                    temp[to] = prices[from] + cost;
                    updated = true;
                }
            }

            prices = temp;
            if (!updated) {
                break;
            }
        }

        return prices[dst] == INF ? -1 : prices[dst];
    }
}