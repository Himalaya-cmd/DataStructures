class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefix1 = new long[n];
        long sum=0;
        for(int i=0;i<n;i++){
            sum+=nums[i];
            prefix1[i] = sum/(i+1);
        }
        long[] prefix2 = new long[n];
        prefix2[n-1] = 0;
        for(int i=0;i<n-1;i++){
            sum-=nums[i];
            prefix2[i]=sum/(n-i-1);
        }
        long ans = Long.MAX_VALUE;
        int idx=-1;
        for(int i=0;i<n;i++){
            long abs = Math.abs(prefix1[i] - prefix2[i]);
            if(abs<ans){
                ans = abs;
                idx=i;
            }
        }
        return idx;
    }
}