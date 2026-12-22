// Last updated: 12/22/2026, 10:55:58 AM
1class Solution {
2    public int maxProfit(int[] prices) {
3        int m=prices[0];
4        int profit=0;
5        for(int i=1;i<prices.length;i++){
6            if(prices[i]<m){
7                m=prices[i];
8            }
9            int p=prices[i]-m;
10            if(p>profit){
11                profit=p;
12            }
13        }
14        return profit;
15    }
16}
17