class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();
        for(int i=0;i<s.length();i++){
            char ct = s.charAt(i);
            if(ct=='(' || ct=='{' || ct=='[')st.push(ct);
            else{
                if(st.isEmpty())return false;
                char temp = st.pop();
                if(!checkmaro(temp,ct)){
                    return false;
                }
            }
        }
        return st.isEmpty();
    }
    boolean checkmaro(char ct, char temp){
        if((ct=='(' && temp==')') || (ct=='{' && temp=='}') || (ct=='[' && temp==']'))return true;
        return false;
    }
}