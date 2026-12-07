class Solution{
    int fun(int []dp,int []coins,int amount){
        if(amount<0) return Integer.MAX_VALUE/2;
        if(amount==0) return 0;
        if(dp[amount]!=-1) return dp[amount];
        int ans=Integer.MAX_VALUE/2;
        for(int i=coins.length-1;i>=0;i--){
            ans=Math.min(ans,1+fun(dp,coins,amount-coins[i]));
        }
        return dp[amount]=ans;
    }
    public int coinChange(int[] coins, int amount){
        int []dp=new int[amount+1];
        Arrays.fill(dp,-1);
        int x=fun(dp,coins,amount);
        return (x==Integer.MAX_VALUE/2)?-1:x;
    }
}