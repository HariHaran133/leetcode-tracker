// Last updated: 10/12/2026, 21:40:03
1class Solution {
2    public int removeDuplicates(int[] nums) {
3        int i = 0;
4        for(int j=1;j<nums.length;j++){
5            if(nums[i] != nums[j]){
6                nums[i+1] = nums[j];
7                i++;
8
9            }
10        }
11        return i+1;
12        
13    }
14}