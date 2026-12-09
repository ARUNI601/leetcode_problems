class Solution {
    public void reverseString(char[] s) {
        int n = s.length;
        String st = new String(s);
        StringBuffer sb = new StringBuffer(st);
        sb.reverse();
        String st2 = sb.toString();
        for (int i = 0; i < n; i++) {
            s[i] = st2.charAt(i);
        }
    }
}
