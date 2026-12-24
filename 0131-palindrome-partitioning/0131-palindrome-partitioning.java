class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ans = new ArrayList<>();
        List<String> temp = new ArrayList<>();
        fill(0,s,temp,ans);
        return ans;
    }
    void fill(int idx,String s,List<String> temp,List<List<String>> ans){
        if(idx==s.length()){
            ans.add(new ArrayList<>(temp));
            return;
        }
        for(int i=idx;i<s.length();i++){
            if(ispali(s.substring(idx,i+1))){
                temp.add(s.substring(idx,i+1));
                fill(i+1,s,temp,ans);
                temp.remove(temp.size()-1);
            }
        }
    }
    boolean ispali(String s){
        int i=0,j=s.length()-1;
        while(i<=j){
            if(s.charAt(i)!=s.charAt(j))return false;
            i++;
            j--;
        }
        return true;
    }
}