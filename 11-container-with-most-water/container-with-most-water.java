class Solution {
    public int maxArea(int[] height) {
        int max = 0;
        int r = height.length-1;
        int l = 0;
        while(l<=r){
            int diff = r-l;
            int min = 0;
            if(height[l]>height[r]){
                min = height[r];
                r--;
            }
            else{
                min = height[l];
                l++;
            }
            max = Math.max(max,min*diff);
        }
        return max;
    }
}