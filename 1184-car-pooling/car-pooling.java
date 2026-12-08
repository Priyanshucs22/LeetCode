class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int n = 0;

        for (int[] tr : trips) {
            n = Math.max(n, tr[2]);
        }
        int[] diff = new int[n+1];
        for(int[] tr:trips){
            int pas = tr[0];
            int from = tr[1];
            int to = tr[2];
            diff[from] += pas;
            diff[to] -= pas;
        }
        long sum = 0;
        for(int i=0;i<=n;i++){
            sum += diff[i];
            if(sum>capacity) return false;
        }
        return true;
    }
}