

class Solution {
    public int swimInWater(int[][] grid) {
        int n = grid.length;
        boolean[][] visited = new boolean[n][n];
        
        // Min-heap storing {elevation, row, col}, sorted by elevation
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        
        pq.offer(new int[]{grid[0][0], 0, 0});
        visited[0][0] = true;
        
        int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
        int maxTime = 0;
        
        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int elev = current[0];
            int r = current[1];
            int c = current[2];
            
            maxTime = Math.max(maxTime, elev);
            
            // Reached the bottom-right corner
            if (r == n - 1 && c == n - 1) {
                return maxTime;
            }
            
            for (int[] dir : directions) {
                int nr = r + dir[0];
                int nc = c + dir[1];
                
                if (nr >= 0 && nr < n && nc >= 0 && nc < n && !visited[nr][nc]) {
                    visited[nr][nc] = true;
                    pq.offer(new int[]{grid[nr][nc], nr, nc});
                }
            }
        }
        
        return maxTime;
    }
}
