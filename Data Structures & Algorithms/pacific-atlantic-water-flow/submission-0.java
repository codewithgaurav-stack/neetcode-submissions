

class Solution {
    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> result = new ArrayList<>();
        if (heights == null || heights.length == 0 || heights[0].length == 0) {
            return result;
        }

        int rows = heights.length;
        int cols = heights[0].length;

        boolean[][] pacific = new boolean[rows][cols];
        boolean[][] atlantic = new boolean[rows][cols];

        Queue<int[]> pacificQueue = new ArrayDeque<>();
        Queue<int[]> atlanticQueue = new ArrayDeque<>();

        // Top and left edges border the Pacific; bottom and right edges border the Atlantic
        for (int r = 0; r < rows; r++) {
            pacific[r][0] = true;
            pacificQueue.offer(new int[]{r, 0});

            atlantic[r][cols - 1] = true;
            atlanticQueue.offer(new int[]{r, cols - 1});
        }

        for (int c = 0; c < cols; c++) {
            pacific[0][c] = true;
            pacificQueue.offer(new int[]{0, c});

            atlantic[rows - 1][c] = true;
            atlanticQueue.offer(new int[]{rows - 1, c});
        }

        bfs(heights, pacificQueue, pacific, rows, cols);
        bfs(heights, atlanticQueue, atlantic, rows, cols);

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (pacific[r][c] && atlantic[r][c]) {
                    result.add(List.of(r, c));
                }
            }
        }

        return result;
    }

    private void bfs(int[][] heights, Queue<int[]> queue, boolean[][] visited, int rows, int cols) {
        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int r = curr[0];
            int c = curr[1];

            for (int[] d : DIRS) {
                int nr = r + d[0];
                int nc = c + d[1];

                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols
                        && !visited[nr][nc]
                        && heights[nr][nc] >= heights[r][c]) {
                    visited[nr][nc] = true;
                    queue.offer(new int[]{nr, nc});
                }
            }
        }
    }
}