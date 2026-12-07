class Solution{
    int fun(int []dp,int n){
        if(n<=2) return dp[n]=1;
        if(dp[n]!=-1) return dp[n];
        int ans=-1;
        for(int i=n-1;i>0;i--){
            ans=Math.max(ans,Math.max(i*(n-i),i*fun(dp,n-i)));
        }
        return dp[n]=ans;
    }
    public int integerBreak(int n){
        int []dp=new int[n+1];
        Arrays.fill(dp,-1);
        return fun(dp,n);
    }
}