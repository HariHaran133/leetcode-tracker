// Last updated: 28/12/2026, 12:25:06
1class Solution {
2    public int maxProduct(int[] nums) {
3        int max = Integer.MIN_VALUE;
4        int max2 = Integer.MIN_VALUE;
5
6        for(int i=0;i<nums.length;i++){
7            if(nums[i] > max){
8                max2 = max;
9                max = nums[i];
10            }
11
12            else if(nums[i] > max2){
13                max2 = nums[i];
14            }
15        }
16
17        return (max-1)*(max2-1);
18        
19    }
20}