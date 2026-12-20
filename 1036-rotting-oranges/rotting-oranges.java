class Solution {
    public int orangesRotting(int[][] grid) {
        int[][] dirs = { { 1, 0 }, { 0, 1 }, { -1, 0 }, { 0, -1 } };
        int r = grid.length;
        int c = grid[0].length;
        int fr = 0;
        Queue<int[]> q = new LinkedList<>();
        for (int i = 0; i < r; i++) {
            for (int j = 0; j <c; j++) {
                if (grid[i][j] == 2) {
                    q.add(new int[] { i, j });
                }
                if(grid[i][j]==1) fr++;
            }
        }
        if(fr==0) return 0;
        int cnt = 0;
        while(!q.isEmpty()){
            int size = q.size();
            for(int i=0;i<size;i++){
                int[] node = q.poll();
                int x = node[0];
                int y = node[1];
                for(int[] d:dirs){
                    int nx = d[0] + x;
                    int ny = d[1] + y;
                    if(nx>=0 && nx<r && ny>=0 && ny<c && grid[nx][ny] == 1){
                        fr--;
                        grid[nx][ny] = 2;
                        q.offer(new int[]{nx,ny});
                    }
                }
            }
            cnt++;  
        }

        return fr == 0 ? cnt-1:-1;
    }
}