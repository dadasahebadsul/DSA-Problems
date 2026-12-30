// 2163. Kth Distinct String in an Array (Easy)
// https://leetcode.com/problems/kth-distinct-string-in-an-array/
// Runtime: 7 ms  Memory: 45.9 MB
class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String,Integer>map=new LinkedHashMap<>();
        for(int i=0;i<arr.length;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        String ans="";
        int i=1;
        for(String s:map.keySet()){
            if(i==k && map.get(s)==1){
                ans=s;
                break;
            }else if(i!=k && map.get(s)==1){
                i++;
            }else{
                continue;
            }
        }
        return ans;
    }
}
