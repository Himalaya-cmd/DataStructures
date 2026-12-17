class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        find(0, candidates, target, ans, new ArrayList<>());
        return ans;
    }

    void find(int i, int[] candidates, int target, List<List<Integer>> ans, List<Integer> temp) {
        if (target == 0) {
            ans.add(new ArrayList<>(temp));
            return;
        }
        if(i == candidates.length || target < 0)return;
        temp.add(candidates[i]);
        find(i, candidates, target - candidates[i], ans, temp);
        temp.remove(temp.size() - 1);
        find(i + 1, candidates, target, ans, temp);
    }
}