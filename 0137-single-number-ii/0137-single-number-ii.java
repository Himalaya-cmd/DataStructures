class Solution {
    public int singleNumber(int[] nums) {
        // har bit find krenge uss number ka step by step
        int result = 0;
        for(int k=0;k<32;k++){
            int countzero=0,countone=0;
            int temp = 1<<k;
            for(int i:nums){
                if((i & temp)==temp){
                    countone++;
                }else{
                    countzero++;
                }
            }
            if(countone%3!=0){
                result = (result | temp);
            }
        }
        return result;
    }
}