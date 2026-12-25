class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int i=0;
        int j=1;
        int profit=0;
        int max=0;
        while(j<n){
            if(prices[j]<prices[i]){
                i=j;
                j++;


            }
            else{
                profit=prices[j]-prices[i];
                j++;
                max=Math.max(profit,max);
            }
        }
        return max;
        
    }
}
