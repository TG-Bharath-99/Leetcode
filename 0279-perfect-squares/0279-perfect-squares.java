class Solution{
    int fun(int []dp,int n){
        if(n==1) return dp[n]=1;
        if(dp[n]!=-1) return dp[n];
        int ans=Integer.MAX_VALUE;
        for(int i=1;i*i<=n;i++){
            ans=Math.min(ans,1+fun(dp,n-i*i));
        }
        return dp[n]=ans;
    }
    public int numSquares(int n){
        int []dp=new int[n+1];
        Arrays.fill(dp,-1);
        dp[0]=0;
        return fun(dp,n);
    }
}