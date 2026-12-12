class Solution {
    public int trap(int[] height) {
        int i = 0;
        int j = height.length-1;
        int maxR = height[j];
        int maxL = height[i];
        int w = 0;
        while(i<j){
            if(maxL<=maxR){
                w+=(maxL- height[i]);
                i++;
                maxL = Math.max(height[i],maxL);
            }else{
                w+=(maxR-height[j]);
                j--;
                maxR = Math.max(height[j],maxR);
            }
        }
        return w;
    }
}