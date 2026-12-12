
class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();
        for(String str : tokens) {
            if(str.equals("+") || str.equals("-") || str.equals("*") || str.equals("/")) {
                int two = st.pop();
                int one = st.pop();
                int ans = 0;
                if(str.equals("+")) {
                    ans = one + two;
                } 
                else if(str.equals("-")) {
                    ans = one - two;
                } 
                else if(str.equals("*")) {
                    ans = one * two;
                } 
                else{
                    ans = one / two;
                }
                st.push(ans);
            } 
            else {
                st.push(Integer.parseInt(str));
            }
        }

        return st.pop();
    }
}
