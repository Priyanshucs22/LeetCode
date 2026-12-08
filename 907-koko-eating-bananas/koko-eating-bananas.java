class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int high = 0;
        int low = 1;
        for(int i=0;i<piles.length;i++){
            high = Math.max(piles[i],high);
        }
        int ans = high;
        while(low<=high){
            int mid = low+(high-low)/2;
            if(can(h,piles,mid)){
                ans = mid;
                high = mid-1;
            }else{
                low = mid+1;
            }
        }
        return ans;
    }
    public static boolean can(int h,int[] piles,int k){
        long ans = 0;
        int n = piles.length;
        for(int i=0;i<n;i++){
            ans += (piles[i]+k-1)/k;
        }
        return h>=ans;
    }
}