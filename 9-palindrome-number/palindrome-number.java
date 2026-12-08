class Solution {
    public boolean isPalindrome(int x) {
        int rev=0;
        int t=x;
        if(x<0)
        {
            return false;
        }
        while(t>0)
        {
            rev=(rev*10)+(t%10);
            t/=10;
        }
        return rev==x;
    }
}