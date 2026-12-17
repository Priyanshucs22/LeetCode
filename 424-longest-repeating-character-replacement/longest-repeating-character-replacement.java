class Solution {
    public int characterReplacement(String s, int k) {
        int l = 0;
        int[] arr = new int[26];
        int res = 0;
        int max = 0;
        for(int r=0;r<s.length();r++){
            char c = s.charAt(r);
            arr[c-'A']++;
            max = Math.max(max,arr[c-'A']);
            if(r - l + 1 - max > k){
                arr[s.charAt(l) - 'A']--;
                l++;
            }
            res = Math.max(res,r-l+1);
        }
        return res;
    }
}