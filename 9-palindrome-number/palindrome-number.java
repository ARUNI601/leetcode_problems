class Solution {
    public boolean isPalindrome(int x) {
        int rev=0;
        int t=x,r;
        if(x<0)
        {
            return false;
        }
        else
        {
            rev=t%10;
            t=t/10;
            while(t>0)
            {
                r=t%10;
                rev=(rev*10)+r;
                t/=10;
            }
        }
        if(rev==x)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}