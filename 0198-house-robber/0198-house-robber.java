class Solution {
    int[] dp;
    public int rob(int[] nums) {
        int ans = 0;
        dp = new int[nums.length];
        Arrays.fill(dp,-1);
        for(int i=0;i<nums.length;i++){
            ans = Math.max(ans,find(i,nums));   
        }
        return ans;
    }
    int find(int i, int[] nums){
        if(i>=nums.length)return 0;
        if(dp[i]!=-1)return dp[i];
        int take = nums[i] + find(i+2,nums);
        int nottake = find(i+1,nums);
        return dp[i] = Math.max(take,nottake);
    }
}