class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        int[] prefixMax = new int[n];
        int[] prefixMin = new int[n];

        prefixMax[0] = nums[0];
        prefixMin[0] = nums[0];

        for(int i=1;i<n;i++){
            int a = prefixMax[i-1]*nums[i];
            int b = prefixMin[i-1]*nums[i];

            prefixMax[i] = Math.max(nums[i],Math.max(a,b));
            prefixMin[i] = Math.min(nums[i],Math.min(a,b));
        }

        int max = Integer.MIN_VALUE;
        for(int i:prefixMax)max = Math.max(i,max);

        return max;
    }
}