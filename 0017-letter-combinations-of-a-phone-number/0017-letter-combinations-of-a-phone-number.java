class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> list = new ArrayList<>();
        String[] characters = {"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        String[] temp = digits.split("");
        int[] nums = new int[temp.length];
        int i=0;
        for(String str:temp){
            nums[i++] = Integer.parseInt(str);
        }
        fill(0,nums,characters,new StringBuilder(),list);
        return list;
    }
    void fill(int i,int[] nums,String[] chars, StringBuilder str,List<String> list){
        if(str.length()==nums.length){
            list.add(str.toString());
            return;
        }
        int dig = nums[i];
        String temp = chars[dig];
        for(int j=0;j<temp.length();j++){
            str.append(temp.charAt(j));
            fill(i+1,nums,chars,str,list);
            str.deleteCharAt(str.length()-1);
        }
    }
} 