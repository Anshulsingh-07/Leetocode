class Solution {
    public String replaceDigits(String s) {
        for(int i = 1;i<s.length();i+=2){
            s = s.substring(0,i)+(char)((int)s.charAt(i-1)+s.charAt(i)-'0')+s.substring(i+1,s.length());
        }
        return s;
    }
}