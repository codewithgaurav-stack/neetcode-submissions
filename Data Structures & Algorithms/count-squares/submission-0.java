

class CountSquares {
    // y -> (x -> frequency of point (x, y))
    private final Map<Integer, Map<Integer, Integer>> pointsByRow;

    public CountSquares() {
        this.pointsByRow = new HashMap<>();
    }

    public void add(int[] point) {
        int x = point[0];
        int y = point[1];
        pointsByRow
            .computeIfAbsent(y, k -> new HashMap<>())
            .merge(x, 1, Integer::sum);
    }

    public int count(int[] point) {
        int qx = point[0];
        int qy = point[1];

        Map<Integer, Integer> sameRow = pointsByRow.get(qy);
        if (sameRow == null) {
            return 0;
        }

        int totalSquares = 0;

        for (Map.Entry<Integer, Integer> entry : sameRow.entrySet()) {
            int px = entry.getKey();
            int countP1 = entry.getValue(); // count of (px, qy)

            int side = Math.abs(px - qx);
            if (side == 0) {
                continue;
            }

            // Two candidate y-coordinates for the remaining two corners
            int[] candidateYs = {qy + side, qy - side};
            for (int ny : candidateYs) {
                Map<Integer, Integer> targetRow = pointsByRow.get(ny);
                if (targetRow == null) {
                    continue;
                }
                int countP2 = targetRow.getOrDefault(qx, 0); // count of (qx, ny)
                int countP3 = targetRow.getOrDefault(px, 0); // count of (px, ny)

                totalSquares += countP1 * countP2 * countP3;
            }
        }

        return totalSquares;
    }
}