class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length;
        int[] indegree = new int[n+1];
        for(int[] ed:edges){
            int u = ed[0]-1;
            int v = ed[1]-1;
            indegree[v]++;
            indegree[u]++;
        }
        for(int i=0;i<=n;i++){
            if(indegree[i] == n ){
                return i+1;
            }
        }
        return -1;
    }
}