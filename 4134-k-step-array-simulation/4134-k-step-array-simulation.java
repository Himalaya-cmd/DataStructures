class Solution {
    public int[] simulateArray(int[] nums, int k) {
        while(k>0){
            change(nums);
            k--;
        }
        return nums;
    }
    void change(int[] nums){
        int[] dup = nums.clone();
        for(int i=0;i<nums.length;i++){
            int change = 0;
            if(i>0 && nums[i]>nums[i-1]){
                change++;
            }
            if(i<nums.length-1 && nums[i]<=nums[i+1]){
                change--;
            }
            dup[i]+=change;
        }
        for(int i=0;i<nums.length;i++){
            nums[i] = dup[i];
        }
    }
}