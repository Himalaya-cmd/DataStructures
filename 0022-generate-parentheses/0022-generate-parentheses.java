class Solution {
    public List<String> generateParenthesis(int n) {
        // max length = 2*n
        // kuch checks jab max length reach ho toh open==close hona chahiye
        List<String> ans = new ArrayList<>();
        fill(ans,0,0,2*n,new StringBuilder());
        return ans;
    }
    void fill(List<String> ans, int openbrac, int closebrac, int max, StringBuilder str){
        if(str.length() == max){
            if(openbrac==closebrac){
                ans.add(str.toString());
            }
            return;
        }
        if(openbrac < max/2) {
            str.append("(");
            fill(ans, openbrac+1, closebrac, max, str);
            str.deleteCharAt(str.length()-1);
        }

        if(closebrac < openbrac) {
            str.append(")");
            fill(ans, openbrac, closebrac+1, max, str);
            str.deleteCharAt(str.length()-1);
        }
    }
}