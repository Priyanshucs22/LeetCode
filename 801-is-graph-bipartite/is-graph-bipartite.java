class Solution {
    public boolean isBipartite(int[][] graph) {
        ArrayList<ArrayList<Integer>> l = new ArrayList<>();
        for(int i=0;i<graph.length;i++){
            l.add(new ArrayList<>());
        }
        for(int i=0;i<graph.length;i++){
            int[] p = graph[i];
            for(int e:p){
                l.get(i).add(e);
            }
        }
        int[] color = new int[graph.length];
        Arrays.fill(color,-1);
        for(int i=0;i<graph.length;i++){
            if(color[i]==-1 && !dfs(l,i,color,0)){
                return false;
            }
        }
        return true;        
    }
    public boolean dfs( ArrayList<ArrayList<Integer>> l, int u,int[] color,int curcol){
        color[u] = curcol;
        for(int ne:l.get(u)){
            if(color[ne] == curcol){
                return false;
            }
            if(color[ne]==-1){
                int newc = 1 - curcol;
                if(!dfs(l,ne,color,newc)) return false;
            }
        }
        return true;
    }
} 