class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        ans(0,ans,new ArrayList<Integer>(),nums);
        return ans;
    }
    void ans(int i, List<List<Integer>> ans,ArrayList<Integer> temp, int[] nums){
        if(i==nums.length){
            ans.add(new ArrayList<>(temp));
            return;
        }
        temp.add(nums[i]);
        ans(i+1,ans,temp,nums);
        temp.remove(temp.size()-1);
        ans(i+1,ans,temp,nums);
    }
}