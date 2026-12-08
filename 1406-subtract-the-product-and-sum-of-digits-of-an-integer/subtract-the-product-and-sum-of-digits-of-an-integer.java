class Solution {
    public int subtractProductAndSum(int n) {
        int diff,pro=1,sum=0,r;
        while(n!=0)
        {
            r=n%10;
            pro*=r;
            sum+=r;
            n/=10;
        }
        diff=pro-sum;
        return diff;
    }
}