class Solution {
    public boolean isIsomorphic(String s, String t) {
     int[] num1=new int[128];
     int[] num2=new int[128];
     char[] p=s.toCharArray();
     char[] q=t.toCharArray();
     for(int i=0;i<s.length();i++){
        if(num1[p[i]]!=num2[q[i]]){
            return false;
        }
        num1[p[i]]=i+1;
        num2[q[i]]=i+1;
     }
     return true;
    }
}