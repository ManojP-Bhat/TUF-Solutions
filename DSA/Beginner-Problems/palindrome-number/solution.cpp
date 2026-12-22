class Solution {
public:
    bool isPalindrome(int n) {
        int rev=0;
        int copy=n;
        while(n>0)
        {
            int lastDigit=n%10;
            rev=(rev*10)+lastDigit;
            n=n/10;
        }
        return rev==copy;
    }
};