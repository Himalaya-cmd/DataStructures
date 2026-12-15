class Solution {
    public String decodeString(String s) {
        Stack<String> st1 = new Stack<>();
        Stack<Integer> st2 = new Stack<>();
        int num = 0;
        StringBuilder str = new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ct = s.charAt(i);
            if(ct>='0' && ct<='9'){
                num = num*10 + (ct-'0');
            }
            else if(ct=='['){
                st2.push(num);
                st1.push(str.toString());
                str = new StringBuilder();
                num=0;
            }else if(ct==']'){
                int key = st2.pop();
                String prev = st1.pop();
                StringBuilder temp = new StringBuilder();
                while(key>0){
                    temp.append(str);
                    key--;
                }
                str = new StringBuilder(prev).append(temp);
            }else{
                str.append(ct);
            }
        }
        return str.toString();
    }
}