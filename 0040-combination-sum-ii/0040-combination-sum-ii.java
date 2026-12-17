class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(candidates);
        find(0, candidates, target, ans, new ArrayList<>());
        return ans;
    }

    void find(int i, int[] candidates, int target,List<List<Integer>> ans, List<Integer> temp) {
        if(target == 0){
            ans.add(new ArrayList<>(temp));
            return;
        }
        for(int start = i;start<candidates.length;start++){
            if(start>i && candidates[start]==candidates[start-1]){
                continue;
            }
            if(target<candidates[start])return;
            temp.add(candidates[start]);
            find(start+1,candidates, target - candidates[start], ans, temp);
            temp.remove(temp.size() - 1);
        }
    }
}