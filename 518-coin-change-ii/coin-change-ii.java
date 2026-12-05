class Solution{
    int fun(int []coins,int [][]dp,int n,int index){
        if(n==0) return 1;
        if(n<0) return 0;
        if(dp[n][index]!=-1) return dp[n][index];
        int ans=0;
        for(int i=index;i>=0;i--){
            ans+=fun(coins,dp,n-coins[i],i);
        }
        return dp[n][index]=ans;
    }
    public int change(int amount, int[] coins){
        int [][]dp=new int[amount+1][coins.length];
        for(int []row : dp){
            Arrays.fill(row,-1);
        }
        return fun(coins,dp,amount,coins.length-1);
    }
}