// Last updated: 08/12/2026, 22:17:35
1class Solution {
2    public int majorityElement(int[] nums) {
3        HashMap<Integer,Integer> map = new HashMap<>();
4
5        int max = 0;
6        int ans = 0;
7
8        for(int num : nums){
9            map.put(num,map.getOrDefault(num,0)+1);
10
11            if(map.get(num)>max){
12                max = Math.max(max,map.get(num));
13                ans = num;
14            }
15        }
16        return ans;
17
18
19
20        
21    }
22}