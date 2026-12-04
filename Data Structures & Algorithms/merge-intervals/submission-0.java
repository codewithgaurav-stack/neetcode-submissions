

class Solution {
    public int[][] merge(int[][] intervals) {
        // Base case: if there is 0 or 1 interval, no merging is needed
        if (intervals == null || intervals.length <= 1) {
            return intervals;
        }

        // 1. Sort the intervals by their start time in ascending order
        // Using Integer.compare avoids potential integer overflow
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> merged = new ArrayList<>();
        
        // Start with the first interval as the active interval to compare against
        int[] currentInterval = intervals[0];
        merged.add(currentInterval);

        // 2. Iterate through the sorted intervals
        for (int[] nextInterval : intervals) {
            int currentEnd = currentInterval[1];
            int nextStart = nextInterval[0];
            int nextEnd = nextInterval[1];

            // Check if intervals overlap (touching endpoints like [1,2] and [2,3] count)
            if (nextStart <= currentEnd) {
                // Merge them by updating the end time of the current interval in the list
                currentInterval[1] = Math.max(currentEnd, nextEnd);
            } else {
                // No overlap: move to the next interval and add it to the result list
                currentInterval = nextInterval;
                merged.add(currentInterval);
            }
        }

        // Convert the List<int[]> back to int[][]
        return merged.toArray(new int[merged.size()][]);
    }
}
