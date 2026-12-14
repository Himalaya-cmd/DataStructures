class Solution {
    public int sumSubarrayMins(int[] arr) {
        int[] nextsmall = nme(arr);
        int[] prevsmall = pme(arr);
        long ans = 0;
        int mod = 1000000007;
        for(int i = 0; i < arr.length; i++){
            long left = i - prevsmall[i];
            long right = nextsmall[i] - i;
            long count = left * right;
            ans=(ans + (arr[i] * count) % mod) % mod;
        }
        return (int)ans;
    }
    int[] nme(int[] arr){
        int n = arr.length;
        int[] nums = new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && arr[st.peek()]>=arr[i])st.pop();
            if(st.isEmpty()){
                nums[i] = n;
            }else{
                nums[i] = st.peek();
            }
            st.push(i);
        }
        return nums;
    }
    int[] pme(int[] arr){
        int n = arr.length;
        int[] nums = new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && arr[st.peek()]>arr[i])st.pop();
            if(st.isEmpty()){
                nums[i] = -1;
            }else{
                nums[i] = st.peek();
            }
            st.push(i);
        }
        return nums;
    }
}