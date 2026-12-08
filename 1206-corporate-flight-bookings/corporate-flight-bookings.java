class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int[] diff = new int[n+1];
        for(int[] bk:bookings){
            int r = bk[0];
            int l = bk[1];
            int val = bk[2];
            diff[r-1] += val;
            diff[l] += -val;
        }
        int sum = 0;
        int[] ans = new int[n];
        for(int i=0;i<n;i++){
            sum+=diff[i];
            ans[i] = sum;
        }
        return ans;
    }
}