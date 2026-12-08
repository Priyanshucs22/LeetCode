class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        if (k <= 1) return 0; 
        int cnt = 0;
        int pr = 1;
        int l = 0;
        for(int i=0;i<nums.length;i++){
            pr *= nums[i];
            while(pr >= k){
                pr /= nums[l++];
            }
            cnt += i-l+1;
        }
        return cnt;
    }
}