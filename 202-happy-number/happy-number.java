class Solution {
    public boolean isHappy(int n) {
        if(n==1 || n==7){
            return true;
        }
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
        if(res==1)
        {
            return true;
        } 
        return false;  
    }
}