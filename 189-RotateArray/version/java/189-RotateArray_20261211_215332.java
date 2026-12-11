// Last updated: 11/12/2026, 21:53:32
1class Solution {
2    public void rotate(int[] nums, int k) {
3        int n = nums.length;
4        k = k%n;
5
6        reverse(nums, 0, n-1);
7        reverse(nums, 0, k-1);
8        reverse(nums, k, n-1);
9    }
10
11    public void reverse(int[] nums, int start, int left){
12        while(start < left){
13            int temp = nums[start];
14            nums[start] = nums[left];
15            nums[left] = temp;
16            start++;
17            left--;
18        }
19    
20        
21    }
22}