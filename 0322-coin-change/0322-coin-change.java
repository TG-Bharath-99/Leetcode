class Solution{
    int fun(int [][]dp,int []coins,int n,int target){
        if(n<0 || target<0) return Integer.MAX_VALUE/2;
        if(target==0) return 0;
        if(dp[n][target]!=-1) return dp[n][target];
        int take=1+fun(dp,coins,n,target-coins[n]);
        int not_take=fun(dp,coins,n-1,target);
        return dp[n][target]=Math.min(take,not_take);
    }
    public int coinChange(int[] coins, int amount){
        int [][]dp=new int[coins.length+1][amount+1];
        for(int []row : dp){
            Arrays.fill(row,-1);
        }
        int x=fun(dp,coins,coins.length-1,amount);
        return (x==Integer.MAX_VALUE/2)?-1:x;
    }
}