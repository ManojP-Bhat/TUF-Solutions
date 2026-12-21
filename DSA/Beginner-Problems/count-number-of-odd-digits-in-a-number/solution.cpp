class Solution {
public:
    int countOddDigit(int n) {
        int count=0;
        int sum=0;
        while(n>0){
            sum=n%10;
            if(sum%2!=0){
                count++;
            }
            n=n/10;
        }
        return count;
    }
};