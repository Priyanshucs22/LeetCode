class Solution {
    public int minimumEffortPath(int[][] heights) {
        int rows = heights.length;
        int cols = heights[0].length;
        int[][] dist = new int[rows][cols];
        for (int[] d : dist) {
            Arrays.fill(d, Integer.MAX_VALUE);
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[2], b[2]));
        pq.offer(new int[]{0, 0, 0});
        dist[0][0] = 0;
        int[][] dirs = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
        while (!pq.isEmpty()) {
            int[] node = pq.poll();
            int x = node[0];
            int y = node[1];
            int dif = node[2];
            // Skip stale entries where we already found a lower-effort path to (x, y)
            if (dif > dist[x][y]) continue;
            if (x == rows - 1 && y == cols - 1) return dif;
            for (int[] d : dirs) {
                int nx = x + d[0];
                int ny = y + d[1];
                if (nx >= 0 && nx < rows && ny >= 0 && ny < cols) {
                    int abs = Math.abs(heights[x][y] - heights[nx][ny]);
                    int newEffort = Math.max(dif, abs);
                    // Relax ONLY if we found a strictly smaller effort path to (nx, ny)
                    if (newEffort < dist[nx][ny]) {
                        dist[nx][ny] = newEffort;
                        pq.offer(new int[]{nx, ny, newEffort});
                    }
                }
            }
        }

        return dist[rows - 1][cols - 1];
    }
}