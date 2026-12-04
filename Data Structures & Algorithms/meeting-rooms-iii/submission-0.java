

class Solution {
    public int mostBooked(int n, int[][] meetings) {
        // 1. Sort meetings by original start time
        Arrays.sort(meetings, (a, b) -> Integer.compare(a[0], b[0]));

        // Min-heap of available room numbers (lowest room number first)
        PriorityQueue<Integer> availableRooms = new PriorityQueue<>();
        for (int i = 0; i < n; i++) {
            availableRooms.offer(i);
        }

        // Min-heap of busy rooms: {freeAtTime, roomNumber}
        // Earliest free time first; tie-break by smaller room number
        PriorityQueue<long[]> busyRooms = new PriorityQueue<>((a, b) -> {
            if (a[0] != b[0]) {
                return Long.compare(a[0], b[0]);
            }
            return Long.compare(a[1], b[1]);
        });

        int[] meetingCount = new int[n];

        for (int[] meeting : meetings) {
            long start = meeting[0];
            long end = meeting[1];
            long duration = end - start;

            // 2. Release all rooms that have finished by `start`
            while (!busyRooms.isEmpty() && busyRooms.peek()[0] <= start) {
                availableRooms.offer((int) busyRooms.poll()[1]);
            }

            int room;
            long finishTime;

            if (!availableRooms.isEmpty()) {
                // 3a. A room is available: pick lowest-numbered room
                room = availableRooms.poll();
                finishTime = end;
            } else {
                // 3b. No room available: delay until earliest room frees up
                long[] earliest = busyRooms.poll();
                room = (int) earliest[1];
                finishTime = earliest[0] + duration;
            }

            meetingCount[room]++;
            busyRooms.offer(new long[]{finishTime, room});
        }

        // 4. Find room with max meetings (lowest index on ties)
        int bestRoom = 0;
        for (int i = 1; i < n; i++) {
            if (meetingCount[i] > meetingCount[bestRoom]) {
                bestRoom = i;
            }
        }

        return bestRoom;
    }
}