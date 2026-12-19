class Solution {
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int dis = Math.abs(points[i][0] - points[j][0])
                        + Math.abs(points[i][1] - points[j][1]);
                adj.get(i).add(new int[]{j, dis});
                adj.get(j).add(new int[]{i, dis});
            }
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        boolean[] inMST = new boolean[n];
        pq.offer(new int[]{0, 0}); 
        int totalCost = 0;
        int visitedCount = 0;
        while (!pq.isEmpty() && visitedCount < n) {
            int[] curr = pq.poll();
            int u = curr[0];
            int wt = curr[1];
            if (inMST[u]) continue;
            inMST[u] = true;
            totalCost += wt;  
            visitedCount++;
            for (int[] ne : adj.get(u)) {
                int v = ne[0];
                int edgeWt = ne[1];
                if (!inMST[v]) {
                    pq.offer(new int[]{v, edgeWt});
                }
            }
        }
        return totalCost;
    }
}