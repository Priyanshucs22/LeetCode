class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        ArrayList<int[]> l = new ArrayList();
        l.add(intervals[0]);
        for(int i =1;i<intervals.length;i++){
            int[] last = l.get(l.size()-1);
            int[] cur = intervals[i];
            if(cur[0]<=last[1]){
                last[1] = Math.max(last[1],cur[1]);
            }else{
                l.add(cur);
            }
        }     
        return l.toArray(new int[0][]);

    }
}