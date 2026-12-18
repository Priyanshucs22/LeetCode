class Solution {
    public int findMaxLength(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,-1);
        int cur = 0;
        int max = 0;
        for(int i=0;i<nums.length;i++){
            cur += nums[i]==0?-1:1;
            System.out.println(cur);
            if(map.containsKey(cur)){
                max = Math.max(max,i-map.get(cur));
            }
            else map.put(cur,i);
        }
        return max;
        
    }
}