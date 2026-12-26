// 4212. Toggle Light Bulbs (Easy)
// https://leetcode.com/problems/toggle-light-bulbs/
// Runtime: 6 ms  Memory: 46 MB
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer>list=new ArrayList<>();
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<bulbs.size();i++){
            map.put(bulbs.get(i),map.getOrDefault(bulbs.get(i),0)+1);
        }
        for(int num:map.keySet()){
            if(map.get(num)%2!=0){
                list.add(num);
            }
        }
        Collections.sort(list);
        return list;
    }
}
