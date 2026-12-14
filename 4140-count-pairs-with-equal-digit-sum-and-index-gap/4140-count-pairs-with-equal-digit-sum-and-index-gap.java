class Solution {
    public long countPairs(int[] nums, int d) {
        long ans = 0;
        int n = nums.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=d;i<n;i++){
            int curr = nums[i-d];
            int sum1=0;
            while(curr>0){
                int rem = curr%10;
                sum1+=rem;
                curr/=10;
            }
            map.put(sum1,map.getOrDefault(sum1,0)+1);
            int demo = nums[i];
            int sum2=0;
            while(demo>0){
                int rem = demo%10;
                sum2+=rem;
                demo/=10;
            }
            int pairs = map.getOrDefault(sum2,0);
            ans+=pairs;
        }
        return ans;
    }
}