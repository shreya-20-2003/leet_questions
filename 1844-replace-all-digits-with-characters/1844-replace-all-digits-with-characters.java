class Solution {
    public String replaceDigits(String s) {
        int ln = s.length();
        char[] ch=s.toCharArray();
        for (int i = 1; i < ln; i += 2) {
        char character=ch[i-1];
        int number=(int)ch[i]-'0';

        char new_digit=(char)((int)character+number);
        ch[i]=new_digit;
        }

        String ans=new String(ch);

        return ans;

    }
}