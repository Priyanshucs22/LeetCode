class Solution {
    public int[] dailyTemperatures(int[] t) {
        Deque<Integer> st = new ArrayDeque<>();
        int[] ans = new int[t.length];
        for(int i = 0;i<t.length;i++){
            while(!st.isEmpty() && t[i]>t[st.peek()]){
                int pr = st.pop();
                ans[pr] = i-pr;
            }
            st.push(i);
        }
        return ans;
    }
}