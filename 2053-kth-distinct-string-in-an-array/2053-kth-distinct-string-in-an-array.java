class Solution {
    public String kthDistinct(String[] arr, int k) {
        List<String> list = new ArrayList<>();
        List<String> list2 = new ArrayList<>();
        for(String str: arr){
            if(list.contains(str)){
                list2.add(str);
            }
            list.add(str);
        }
        // IO.println(list2);
        for(String str: arr){
            if(!list2.contains(str)){
                k--;
            }
            if(k==0)return str;
        }
        return "";
    }
}