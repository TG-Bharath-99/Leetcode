class Solution{
    int fun(String s,int n,int [][]dp,int status){
        if(n<0) return 0;
        if(dp[n][status]!=-1) return dp[n][status];
        int take=Integer.MAX_VALUE/2;
        int nottake=Integer.MAX_VALUE/2;
        if(s.charAt(n)=='.'){
                take=1+fun(s,n-1,dp,1);
                nottake=fun(s,n-1,dp,0);
        }
        else{
            if(status==1){
                nottake=fun(s,n-1,dp,0);
            }
            else{
                if(n>0 && s.charAt(n-1)=='.'){
                    take=1+fun(s,n-2,dp,1);
                }
                else{
                    return Integer.MAX_VALUE/2;
                }
            }
        }
        return dp[n][status]=Math.min(take,nottake);
    }
    public int minimumBuckets(String hamsters){
        int [][]dp=new int[hamsters.length()][2];
        for(int []row : dp){
            Arrays.fill(row,-1);
        }
        int x=fun(hamsters,hamsters.length()-1,dp,0);
        return x>=Integer.MAX_VALUE/2?-1:x;
    }
}