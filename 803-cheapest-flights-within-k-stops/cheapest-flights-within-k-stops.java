class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        int[] dist = new int[n];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[src] = 0;
        for(int i=0;i<=k;i++){
            int[] temp = dist.clone();
            for(int[] ed:flights){
                int u = ed[0];
                int v = ed[1];
                int ct = ed[2];
                if(dist[u]!=Integer.MAX_VALUE && dist[u] + ct < temp[v]){
                    temp[v] = dist[u] + ct;
                }
            }
            dist = temp;
        }
        return dist[dst]==Integer.MAX_VALUE ? -1 : dist[dst];
    }
}