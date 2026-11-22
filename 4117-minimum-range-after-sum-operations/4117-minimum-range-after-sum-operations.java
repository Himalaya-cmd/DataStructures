class Solution {
    public int minRange(int a, int b, int c) {
        int[] arr = new int[]{a,b,c};
        int ra = Math.max(arr[0],Math.max(arr[1],arr[2])) - Math.min(arr[0],Math.min(arr[1],arr[2]));
        for(int i=0;i<3;i++){
            arr[i] = arr[(i+1)%3] + arr[(i+2)%3];
            int range = Math.max(arr[0],Math.max(arr[1],arr[2])) - Math.min(arr[0],Math.min(arr[1],arr[2]));
            ra = Math.min(ra,range);
            arr = new int[]{a,b,c};
        }
        return ra;
    }
}