// 4275. Traffic Signal Color (Easy)
// https://leetcode.com/problems/traffic-signal-color/
// Runtime: 1 ms  Memory: 42.9 MB
class Solution {
    public String trafficSignal(int timer) {
        if(timer==0){
            return "Green";
        }else if(timer==30){
            return "Orange";
        }else if(timer>30 && timer<=90){
            return "Red";
        }else{
            return "Invalid";
        }
    }
}
