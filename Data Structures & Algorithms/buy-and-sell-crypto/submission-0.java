class Solution {
    public int maxProfit(int[] prices) {
        int res =0;

        int left = 0;
        int right = 1;

        while(left <prices.length && right < prices.length){
            int profit = prices[right]-prices[left];
            res = Math.max(res,profit);
            if(profit<0) left++;
            else right++;
        }
        return res;
    }
}
