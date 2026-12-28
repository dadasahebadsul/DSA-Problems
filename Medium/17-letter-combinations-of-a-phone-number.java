// 17. Letter Combinations of a Phone Number (Medium)
// https://leetcode.com/problems/letter-combinations-of-a-phone-number/
// Runtime: 3 ms  Memory: 48.7 MB
class Solution {
    static String[]keyPad={
        "",
        "",
        "abc",
        "def",
        "ghi",
        "jkl",
        "mno",
        "pqrs",
        "tuv",
        "wxyz"
    };
    public List<String> letterCombinations(String digits) {
        List<String> list=new ArrayList<>();
        solve(digits,0,"",list);
        return list;
    }
    public void solve(String digits,int idx,String str,List<String> list){
        if(idx==digits.length()){
            list.add(str);
            return;
        }
        char ch=digits.charAt(idx);
        int num=(int)ch-'0';
        String kp=keyPad[num];
        for(int i=0;i<kp.length();i++){
            solve(digits,idx+1,str+kp.charAt(i),list);
        }
    }
}
