class Solution {
    class DSU{
        int[] parent;
        int[] rank;
        DSU(int n){
            parent = new int[n];
            rank = new int[n];
            for(int i=0;i<n;i++){
                parent[i] = i;
                rank[i] = 1;
            }
        }
        int find(int k){
            if(parent[k]==k)return k;
            return parent[k] = find(parent[k]);
        }

        boolean union(int u, int v){
            int pu = find(u);
            int pv = find(v);
            if(pu==pv)return false;
            if(rank[pu]<rank[pv]){
                parent[pu] = pv;
                rank[pv]++;
            }else{
                parent[pv] = pu;
                rank[pu]++;
            }
            return true;
        }
    }
    public int minOperations(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i:nums){
            if(!map.containsKey(i)){
                map.put(i,map.size());
            }
        }
        int k = map.size();
        DSU dsu = new DSU(k);
        for (int i=0;i<nums.length/2;i++) {
            int a = map.get(nums[i]);
            int b = map.get(nums[nums.length - 1 - i]);
            if(!dsu.union(a,b)){
                dsu.union(a,b);
            }
        }
        Set<Integer> set = new HashSet<>();
        for(int i=0;i<k;i++) {
            set.add(dsu.find(i));
        }
        return k-set.size();
    }
}