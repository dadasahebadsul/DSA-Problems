// 4330. Minimum Lights to Illuminate a Road (Medium)
// https://leetcode.com/problems/minimum-lights-to-illuminate-a-road/
// Runtime: 10 ms  Memory: 193.3 MB
class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int[]diff=new int[n+1];

        //Searching for existing bulb
        for(int i=0;i<n;i++){
            if(lights[i]>0){
                int left=Math.max(0,i-lights[i]);
                int right=Math.min(n-1,i+lights[i]);

                diff[left]++;
                diff[right+1]--;
            }
        }
        int active=0;
        int i=0;
        int ans=0;

        while(i<n){
            active+=diff[i];
            if(active>0){
                i++;
                continue;
            }

            int bulb=Math.min(n-1,i+1);
            ans++;

            active++;
            int right=Math.min(n-1,bulb+1);
            diff[right+1]--;
            i++;
        }
        return ans;
    }
}
