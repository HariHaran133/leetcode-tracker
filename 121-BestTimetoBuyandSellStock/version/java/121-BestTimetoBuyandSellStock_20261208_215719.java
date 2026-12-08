// Last updated: 08/12/2026, 21:57:19
1class Solution {
2    public int maxProfit(int[] prices) {
3        int i = 0;
4        int profit = 0;
5        int max_profit = 0;
6        for(int j=1;j<prices.length;j++){
7            if(prices[j]>prices[i]){
8                profit = prices[j] - prices[i];
9                max_profit = Math.max(profit,max_profit);
10            }
11            else if(prices[j]<prices[i]){
12                i = j;
13            }
14
15        }
16        return max_profit;
17        
18    }
19}