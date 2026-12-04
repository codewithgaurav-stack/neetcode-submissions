

class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        if (intervals == null || intervals.length <= 1) {
            return 0;
        }

        // 1. Sort intervals by their END time in ascending order
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));

        int removedCount = 0;
        // Keep the first interval (the one that finishes earliest)
        int prevEnd = intervals[0][1];

        // 2. Iterate starting from the second interval
        for (int i = 1; i < intervals.length; i++) {
            // Overlap condition: current start is strictly less than previous end
            if (intervals[i][0] < prevEnd) {
                // Remove current interval since it starts before prevEnd finishes
                removedCount++;
            } else {
                // No overlap: keep this interval and update prevEnd
                prevEnd = intervals[i][1];
            }
        }

        return removedCount;
    }
}