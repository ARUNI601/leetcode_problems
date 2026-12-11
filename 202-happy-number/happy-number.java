class Solution {
    public boolean isHappy(int n) {
        int res=n,r=0;
        while(res!=1 && res!=4)
        {
            res=0;
            while(n!=0)
            {
                r=n%10;
                res+=r*r;
                n/=10;
            }
            n=res;
        }
        return res==1; 
    }
}