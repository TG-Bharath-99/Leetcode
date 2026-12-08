class Solution{
    int ans=0;
    void fun(int []dp,int []prices,int n){
        if(n==0){
            dp[n]=prices[n];
            return;
        }
        fun(dp,prices,n-1);
        dp[n]=Math.min(dp[n-1],prices[n]);
        ans=Math.max(ans,prices[n]-dp[n]);
    }
    public int maxProfit(int[] prices){
        int []dp=new int[prices.length];
        fun(dp,prices,prices.length-1);
        return ans;
    }
}