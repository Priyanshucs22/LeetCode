class Solution {
    public int[] findOrder(int numCourses, int[][] pre) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }
        int[] indegree = new int[numCourses];
        for(int[] p:pre){
            int u = p[0];
            int v = p[1];
            adj.get(v).add(u);
            indegree[u]++;
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<numCourses;i++){
            if(indegree[i] == 0){
                q.add(i);
            }
        }
        ArrayList<Integer> l = new ArrayList<>();
        while(!q.isEmpty()){
            int v = q.poll();
            l.add(v);
            for(int ne:adj.get(v)){
                indegree[ne]--;
                if(indegree[ne] == 0){
                    q.offer(ne);
                }
            }
        }
        if (l.size() != numCourses) return new int[0];
        int[] res = new int[l.size()];
        for(int i=0;i<l.size();i++){
            res[i] = l.get(i);
        }
        return res;
    }
}