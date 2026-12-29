class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] arr = new int[101];
        for(int i=0;i<bulbs.size();i++){
            arr[bulbs.get(i)]++;
        }
        List<Integer> ans = new ArrayList<>();
        for(int i=0;i<bulbs.size();i++){
            if(arr[bulbs.get(i)]%2!=0){
                if(!ans.contains(bulbs.get(i)))ans.add(bulbs.get(i));
            }
        }
        Collections.sort(ans);
        return ans;
    }
}