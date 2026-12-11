class Solution {
    public boolean isIsomorphic(String s, String t) {
        Map<Character,Character> mp=new HashMap<>(); 
        char l,k;
        boolean f;
        for(int i=0;i<s.length();i++)
        {
            l=s.charAt(i);
            k=t.charAt(i);
            f=false;
            if(mp.containsKey(l) && mp.containsValue(k))
            {
                if(!Objects.equals(mp.get(l),k))
                {
                    return false;
                }
            }
            else if(!mp.containsKey(l) && mp.containsValue(k) || (mp.containsKey(l) && !mp.containsValue(k)))
            {
                return false;
            }
            else
            {
                mp.putIfAbsent(l,k);
            }
        }
        return true;
    }
}