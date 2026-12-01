class Solution{
    int fun(int []dp,int n){
        if(n<=2) return 1;
        if(dp[n]!=-1) return dp[n];
        int ans=Integer.MIN_VALUE;
        for(int i=1;i<n;i++){
            int temp=Math.max(i*(n-i),i*fun(dp,n-i));
            ans=Math.max(ans,temp);
        }
        return dp[n]=ans;
    }
    public int integerBreak(int n){
        int []dp=new int[n+1];
        Arrays.fill(dp,-1);
        return fun(dp,n);
    }
}