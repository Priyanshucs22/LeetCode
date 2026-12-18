class Solution {
    public int findMaxLength(int[] nums) {
        int n = nums.length;
        int[] firstSeen = new int[2 * n+1];
        Arrays.fill(firstSeen, -2); 
        firstSeen[n] = -1;
        int cur = 0;
        int max = 0;

        for (int i = 0; i < n; i++) {
            cur += nums[i] == 0 ? -1 : 1;
            int idx = cur + n;

            if (firstSeen[idx] != -2) {
                max = Math.max(max, i - firstSeen[idx]);
            } else {
                firstSeen[idx] = i;
            }
        }

        return max;
    }
}