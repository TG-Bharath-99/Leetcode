class Solution{
    int fun(int [][]dp,int curr,int target){
        if(target==0) return 1;
        if(target<0 || curr<=0) return 0;
        if(dp[curr][target]!=-1) return dp[curr][target];
        int take=curr*fun(dp,curr,target-curr);
        int not_take=fun(dp,curr-1,target);
        return dp[curr][target]=Math.max(take,not_take);
    }
    public int integerBreak(int n){
        int [][]dp=new int[n+1][n+1];
        for(int []row : dp){
            Arrays.fill(row,-1);
        }
        return fun(dp,n-1,n);
    }
}