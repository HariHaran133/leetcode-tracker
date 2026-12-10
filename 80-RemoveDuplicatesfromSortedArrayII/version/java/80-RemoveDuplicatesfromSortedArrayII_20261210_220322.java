// Last updated: 10/12/2026, 22:03:22
1class Solution {
2    public int removeDuplicates(int[] nums) {
3        int i = 0;
4        for(int j = 0;j<nums.length;j++){
5            if(i<2||nums[j]!=nums[i-2]){
6                nums[i] = nums[j];
7                i++;
8            }
9        }
10        return i;
11        
12    }
13}