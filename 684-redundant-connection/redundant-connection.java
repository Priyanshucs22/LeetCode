class Solution {
    int[] parent;
    int[] rank;
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        parent = new int[n];
        rank = new int[n];
        for(int i=0;i<n;i++) parent[i] = i;
        int[] ans = new int[2];
        for(int[] ed:edges){
            int u = ed[0];
            int v = ed[1];
            int p1 = find(u-1);
            int p2 = find(v-1);
            if(p1!=p2){
                union(p1,p2);
            }else{
                ans[0] = u;
                ans[1] = v;
            }
        }
        return ans;
    }
    public int find(int x){
        if(parent[x]!=x){
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
    public void union(int p1,int p2){
        if(rank[p1] > rank[p2]){
            parent[p2] = p1;
        }
        else if(rank[p1] < rank[p2]){
            parent[p1] = p2;
        }
        else{
            parent[p1] = p2;
            rank[p2]++;
        }
    }
}