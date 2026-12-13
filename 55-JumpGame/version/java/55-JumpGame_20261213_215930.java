// Last updated: 13/12/2026, 21:59:30
1class Solution {
2    public boolean canJump(int[] nums) {
3        int maxReach = 0;
4
5        for (int i = 0; i < nums.length; i++) {
6
7            if (i > maxReach) {
8                return false;
9            }
10
11            maxReach = Math.max(maxReach, i + nums[i]);
12        }
13
14        return true;
15        
16    }
17}