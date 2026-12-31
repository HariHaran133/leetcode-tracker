// Last updated: 31/12/2026, 10:23:15
1class Solution {
2    public void reverseString(char[] s) {
3        int i=0;
4        for(int j=s.length-1;j>i;j--){
5            char c = s[i];
6            s[i] = s[j];
7            s[j] = c;
8            i++;
9
10        }
11        System.out.print(Arrays.toString(s));
12
13    }
14}