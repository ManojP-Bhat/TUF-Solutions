class Solution {
    public int setRightmostUnsetBit(int n) {
        if((n&(n+1))==0){
            return n;
        }
        int nextValue=n+1;
        return n|nextValue;
    }
}