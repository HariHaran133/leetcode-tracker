// Last updated: 30/12/2026, 12:23:31
1class Solution {
2    public int singleNumber(int[] nums) {
3        HashSet<Integer> set = new HashSet<>();
4
5        for(int num:nums){
6            if(set.contains(num)){
7                set.remove(num);
8            }
9            else{
10                set.add(num);
11            }
12        }
13        return set.iterator().next();
14
15        
16    }
17}