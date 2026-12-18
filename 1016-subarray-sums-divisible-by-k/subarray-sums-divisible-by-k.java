class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);

        int cur = 0;
        int cnt = 0;
        for (int num : nums) {
            cur += num;
            int mod = (cur % k + k) % k;
            if (map.containsKey(mod)) {
                cnt += map.get(mod);
            }
            map.put(mod, map.getOrDefault(mod, 0) + 1);
        }
        return cnt;
    }
}