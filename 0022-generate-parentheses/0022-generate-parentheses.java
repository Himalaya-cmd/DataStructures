class Solution {
    public List<String> generateParenthesis(int n) {
        // max length = 2*n
        // kuch checks jab max length reach ho toh open==close hona chahiye
        List<String> ans = new ArrayList<>();
        fill(ans,0,0,2*n,new StringBuilder());
        return ans;
    }
    void fill(List<String> ans, int openbrac, int closebrac, int max, StringBuilder str){
        if(openbrac+closebrac>max || openbrac > max/2 || closebrac>max/2)return;
        if(closebrac > openbrac)return;
        if(str.length() == max){
            if(openbrac==closebrac){
                ans.add(str.toString());
            }
            return;
        }
        str.append("(");
        openbrac+=1;
        fill(ans,openbrac,closebrac,max,str);
        openbrac-=1;
        str.deleteCharAt(str.length()-1);
        
        str.append(")");
        closebrac+=1;
        fill(ans,openbrac,closebrac,max,str);
        str.deleteCharAt(str.length()-1);
        closebrac-=1;
    }
}