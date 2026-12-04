
class Solution {
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        if (n <= 1) {
            return 0;
        }

        boolean[] inMst = new boolean[n];
        // Each entry: {edgeCost, targetPointIndex}
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        pq.offer(new int[]{0, 0});

        int totalCost = 0;
        int connectedCount = 0;

        while (!pq.isEmpty() && connectedCount < n) {
            int[] curr = pq.poll();
            int cost = curr[0];
            int u = curr[1];

            if (inMst[u]) {
                continue;
            }

            inMst[u] = true;
            totalCost += cost;
            connectedCount++;

            for (int v = 0; v < n; v++) {
                if (!inMst[v]) {
                    int dist = Math.abs(points[u][0] - points[v][0])
                             + Math.abs(points[u][1] - points[v][1]);
                    pq.offer(new int[]{dist, v});
                }
            }
        }

        return totalCost;
    }
}