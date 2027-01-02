// 1904. Second Largest Digit in a String (Easy)
// https://leetcode.com/problems/second-largest-digit-in-a-string/
// Runtime: 2 ms  Memory: 42.8 MB
class Solution {
    public int secondHighest(String s) {
        int firstLargest=-1;
        int secoundLargest=-1;

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch>='0' && ch<='9'){
                if((ch-'0')>firstLargest){
                    secoundLargest=firstLargest;
                    firstLargest=ch-'0';
                }else if((ch-'0')>=secoundLargest && (ch-'0')<firstLargest){
                    secoundLargest=ch-'0';
                }
            }
        }
        return secoundLargest;
    }
}
