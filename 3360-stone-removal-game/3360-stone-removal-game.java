class Solution {
    //true if Alice
    public boolean canAliceWin(int n) {
        if(n<10)return false;
        int chance=1;
        int temp = 10;
        // 1 = alice
        while(n!=0){
            n-=temp;
            chance = 1 - chance;
            if(n<temp-1){
                if(chance==0)return true;
                else return false;
            }
            temp--;
            IO.println(n);
        }
        if(chance==1)return true;
        return false;
    }
}