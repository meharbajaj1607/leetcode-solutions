class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] ans = new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && temperatures[st.peek()]<=temperatures[i]){ 
                st.pop(); //pop until st is !empty and top<=current
            }
            if(!st.isEmpty()) {
                ans[i] = st.peek()-i;
            } //if st !empty add index
            st.push(i); //else push in stack its largest its index=0
        }
        return ans;
    }
}