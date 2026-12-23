// 3871. Minimum Deletions for At Most K Distinct Characters (Easy)
// https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/
// Runtime: 7 ms  Memory: 43.9 MB
class Solution {
    public int minDeletion(String s, int k) {
        Map<Character,Integer>map=new TreeMap<>();
        for(int i=0;i<s.length();i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        ArrayList<Integer>list=new ArrayList<>();
        for(Character ch:map.keySet()){
            list.add(map.get(ch));
        }
        Collections.sort(list);
        int count=0;
        for(int i=0;i<list.size()-k;i++){
            count+=list.get(i);
        }
        return count;
    }
}
