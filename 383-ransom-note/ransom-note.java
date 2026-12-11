class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        int[] a1=new int[26];
        int[] a2=new int[26];
        for(int i=0;i<ransomNote.length();i++)
        {
            a1[ransomNote.charAt(i) - 'a']++;
        }
        for(int i=0;i<magazine.length();i++)
        {
            a2[magazine.charAt(i) - 'a']++;
        }
        for (int i = 0; i < ransomNote.length(); i++) {
            int idx = ransomNote.charAt(i) - 'a';
            if (a1[idx] > a2[idx]) {
                return false;
            }
        }
        return true;
    }
}