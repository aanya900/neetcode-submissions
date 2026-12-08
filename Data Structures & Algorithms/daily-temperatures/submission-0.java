class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<int[]> st = new Stack<>();
        int n = temperatures.length;
        int[] ans = new int[n];
        for(int i = 0; i < n; i++){
            int t = temperatures[i];
            while(!st.isEmpty() && st.peek()[0] < t){
                int[] pair = st.pop();
                ans[pair[1]] = i - pair[1];
            }
            st.push(new int[]{t, i});
        }
        return ans;
    }
}