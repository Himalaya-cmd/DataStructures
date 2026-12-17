class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        int[] vis = new int[nums.length];
        Arrays.fill(vis,0);
        find(0,nums,ans,new ArrayList<Integer>(),vis);
        return ans;
    }
    void find(int i, int[] nums,List<List<Integer>> ans,ArrayList<Integer> temp,int[] vis){
        if(i==nums.length){
            if(temp.size()==nums.length)ans.add(new ArrayList<>(temp));
            return;
        }
        for(int k=0;k<nums.length;k++){
            if(vis[k]==1)continue;
            vis[k]=1;
            temp.add(nums[k]);
            find(i+1,nums,ans,temp,vis);
            temp.remove(temp.size()-1);
            vis[k]=0;
        }
    }
}