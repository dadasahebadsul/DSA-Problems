// 75. Sort Colors (Medium)
// https://leetcode.com/problems/sort-colors/
// Runtime: 0 ms  Memory: 43 MB
class Solution {
    public void sortColors(int[] nums) {
        int start=0;
        int end=nums.length-1;
        int curr=0;

        while(curr<=end){
            if(nums[curr]==0){
                swap(nums,curr,start);
                start++;
                curr++;
            }else if(nums[curr]==2){
                swap(nums,curr,end);
                end--;
            }else{
                curr++;
            }
        }
    }
    public void swap(int[]nums,int num1,int num2){
        int temp=nums[num1];
        nums[num1]=nums[num2];
        nums[num2]=temp;

    }
}
