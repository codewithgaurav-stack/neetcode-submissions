

class Solution {
    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    private static final char SAFE = 'S';

    public void solve(char[][] board) {
        if (board == null || board.length == 0 || board[0].length == 0) {
            return;
        }

        int rows = board.length;
        int cols = board[0].length;
        Queue<int[]> queue = new ArrayDeque<>();

        // Seed border 'O' cells on left and right edges
        for (int r = 0; r < rows; r++) {
            if (board[r][0] == 'O') {
                board[r][0] = SAFE;
                queue.offer(new int[]{r, 0});
            }
            if (cols > 1 && board[r][cols - 1] == 'O') {
                board[r][cols - 1] = SAFE;
                queue.offer(new int[]{r, cols - 1});
            }
        }

        // Seed border 'O' cells on top and bottom edges
        for (int c = 0; c < cols; c++) {
            if (board[0][c] == 'O') {
                board[0][c] = SAFE;
                queue.offer(new int[]{0, c});
            }
            if (rows > 1 && board[rows - 1][c] == 'O') {
                board[rows - 1][c] = SAFE;
                queue.offer(new int[]{rows - 1, c});
            }
        }

        // Mark all 'O' cells connected to any border 'O'
        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int r = curr[0];
            int c = curr[1];

            for (int[] d : DIRS) {
                int nr = r + d[0];
                int nc = c + d[1];
                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && board[nr][nc] == 'O') {
                    board[nr][nc] = SAFE;
                    queue.offer(new int[]{nr, nc});
                }
            }
        }

        // Capture surrounded 'O's as 'X' and restore safe 'S' cells to 'O'
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (board[r][c] == 'O') {
                    board[r][c] = 'X';
                } else if (board[r][c] == SAFE) {
                    board[r][c] = 'O';
                }
            }
        }
    }
}