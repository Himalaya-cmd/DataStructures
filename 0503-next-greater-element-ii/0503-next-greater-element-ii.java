class Solution {
    public int[] nextGreaterElements(int[] nums) {
        // [1,2,1,1,2,1]
        Stack<Integer> st = new Stack<>();
        int n = nums.length;
        int[] ans = new int[n];
        for(int i=2*n -1;i>=0;i--){
            while(!st.isEmpty() && nums[i%n]>=nums[st.peek()]){
                st.pop();
            }
            if(st.isEmpty())ans[i%n]=-1;
            else ans[i%n] = nums[st.peek()];
            st.push(i%n);
        }
        return ans;
    }
}