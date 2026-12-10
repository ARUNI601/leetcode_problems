class Solution 
{
    public int reverse(int x) 
    {
        int finalNum = 0;
        
        while (x != 0) 
        {
            int lastDig = x % 10;
            if (finalNum > Integer.MAX_VALUE / 10 || (finalNum == Integer.MAX_VALUE / 10 && lastDig > 7)) 
            {
                return 0;
            }
            if (finalNum < Integer.MIN_VALUE / 10 || (finalNum == Integer.MIN_VALUE / 10 && lastDig < -8)) 
            {
                return 0;
            }
            
            finalNum = finalNum * 10 + lastDig;
            x = x / 10;
        }
        
        return finalNum;
    }
}
