

class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        // 1. Sort intervals by start time (left) ascending
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        // 2. Pair each query with its original index and sort by query value ascending
        int m = queries.length;
        int[][] indexedQueries = new int[m][2];
        for (int i = 0; i < m; i++) {
            indexedQueries[i][0] = queries[i];
            indexedQueries[i][1] = i;
        }
        Arrays.sort(indexedQueries, (a, b) -> Integer.compare(a[0], b[0]));

        // 3. Min-heap of active intervals: {length, right}, smallest length first
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> {
            if (a[0] != b[0]) {
                return Integer.compare(a[0], b[0]);
            }
            return Integer.compare(a[1], b[1]);
        });

        int[] result = new int[m];
        int intervalIdx = 0;
        int n = intervals.length;

        // 4. Sweep through sorted queries
        for (int[] qPair : indexedQueries) {
            int q = qPair[0];
            int origIdx = qPair[1];

            // Add all intervals that start at or before `q`
            while (intervalIdx < n && intervals[intervalIdx][0] <= q) {
                int left = intervals[intervalIdx][0];
                int right = intervals[intervalIdx][1];
                int length = right - left + 1;
                minHeap.offer(new int[]{length, right});
                intervalIdx++;
            }

            // Remove intervals that end before `q`
            while (!minHeap.isEmpty() && minHeap.peek()[1] < q) {
                minHeap.poll();
            }

            result[origIdx] = minHeap.isEmpty() ? -1 : minHeap.peek()[0];
        }

        return result;
    }
}