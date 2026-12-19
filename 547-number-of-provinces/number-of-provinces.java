class Solution {
    public int findCircleNum(int[][] isConnected) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        int n = isConnected.length;
        for(int i =0;i<n;i++){
            adj.add(new ArrayList<>());
            for(int j=0;j<isConnected[i].length;j++){
                if(isConnected[i][j]==1) adj.get(i).add(j);
            }
        }
        int cnt = 0;
        boolean[] vis = new boolean[n];
        for(int j=0;j<n;j++){
            if(!vis[j]){
                cnt++;
                dfs(j,adj,vis);
            }
        }
        return cnt;
    }
    public void dfs(int u, ArrayList<ArrayList<Integer>> adj,boolean[] vis){
        vis[u] = true;
        for(int ne:adj.get(u)){
            if(!vis[ne]) dfs(ne,adj,vis);
        }
    }
}