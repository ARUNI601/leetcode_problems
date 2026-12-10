class Solution {
    public int myAtoi(String s) {
        int i = 0, n = s.length();
        while (i < n && s.charAt(i) == ' ') {
            i++;
        }
        int sign = 1;
        if (i < n && (s.charAt(i) == '+' || s.charAt(i) == '-')) {
            if(s.charAt(i) == '-')
            {
                sign=-1;
            }
            else
            {
                sign=1;
            }
            i++;
        }
        long res = 0;
        while (i < n && Character.isDigit(s.charAt(i))) 
        {
            res = res * 10 + (s.charAt(i) - '0');
            if (sign == 1 && res > Integer.MAX_VALUE) 
            {
                return Integer.MAX_VALUE;
            }
            if (sign == -1 && -res < Integer.MIN_VALUE) 
            {
                return Integer.MIN_VALUE;
            }
            i++;
        }
        
        return (int) (res * sign);
    }
}
