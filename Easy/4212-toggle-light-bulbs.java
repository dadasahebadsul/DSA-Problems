// 4212. Toggle Light Bulbs (Easy)
// https://leetcode.com/problems/toggle-light-bulbs/
// Runtime: 4 ms  Memory: 46.1 MB
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[]status=new boolean[101];

        for(int bulb:bulbs){
            status[bulb]=!status[bulb];
        }

        List<Integer>list=new ArrayList<>();
        for(int i=0;i<status.length;i++){
            if(status[i]){
                list.add(i);
            }
        }
        Collections.sort(list);
        return list;
    }
}
