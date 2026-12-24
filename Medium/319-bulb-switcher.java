// 319. Bulb Switcher (Medium)
// https://leetcode.com/problems/bulb-switcher/
// Runtime: 1 ms  Memory: 41.4 MB
class Solution {
    public int bulbSwitch(int n) {
        int count=0;
        for(int i=1;i<=n;i++){
            long square=i*i;
            if(square<=n){
                count++;
            }else{
                break;
            }
        }
        return count;
    }
}
