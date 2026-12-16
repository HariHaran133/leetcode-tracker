// Last updated: 16/12/2026, 23:31:12
1class Solution {
2    public int hIndex(int[] citations) {
3        Arrays.sort(citations);
4
5        int n = citations.length;
6
7        for (int i = 0; i < n; i++) {
8
9            int h = n - i;
10
11            if (citations[i] >= h) {
12                return h;
13            }
14        }
15
16        return 0;
17        
18    }
19}