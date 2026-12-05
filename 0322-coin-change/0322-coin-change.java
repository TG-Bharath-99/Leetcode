class Solution{
    int fun(int []coins,int []dp,int n){
        if(n==0) return 0;
        if(n<0) return 1_000_000_000;
        if(dp[n]!=-1) return dp[n];
        int ans=1_000_000_000;
        for(int i=0;i<coins.length;i++){
            ans=Math.min(ans,1+fun(coins,dp,n-coins[i]));
        }
        return dp[n]=ans;
    }
    public int coinChange(int[] coins, int amount){
        int []dp=new int[amount+1];
        Arrays.fill(dp,-1);
        int x=fun(coins,dp,amount);
        return (x==1_000_000_000)?-1:x;
    }
}