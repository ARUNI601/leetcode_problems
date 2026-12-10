class Solution {
    public int maxProfit(int[] prices) { 
        int k,sell=0,pr=0,h;
        int min=prices[0];
        int max=0;
        int profit=0;
		for(int i=0;i<prices.length;i++)
		{
		    profit=prices[i]-min;
            if(min>prices[i])
            {
                min=prices[i];
            }
            if(max<profit)
            {
                max=profit;
            }
        }
		return max;
    }
}
