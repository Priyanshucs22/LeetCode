class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int l = 0;
        int h = 0;
        for(int i=0;i<weights.length;i++){
            h+=weights[i];
            l = Math.max(weights[i],l);
        }
        int ans = h;
        while(l<=h){
            int mid = l + (h-l)/2;
            if(can(weights,days,mid)){
                ans = mid;
                h = mid-1;
            }else{
                l = mid+1;
            }
        }
        return ans;
    }
    public static boolean can(int[] w,int d,int m){
        int sum = 0;
        int cnt = 1;
        for(int i=0;i<w.length;i++){
            if(sum+w[i]>m){
                sum = 0;
                cnt++;
            }
            sum+=w[i];
        }
        return cnt<=d;
    }
}