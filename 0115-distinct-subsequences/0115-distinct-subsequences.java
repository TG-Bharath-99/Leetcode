class Solution{
    int fun(int [][]dp,String s,String t,int i,int j){
        if(j<0) return 1;
        if(i<0) return 0;
        if(dp[i][j]!=-1) return dp[i][j];
        char c1=s.charAt(i);
        char c2=t.charAt(j);
        if(c1==c2){
            return dp[i][j]=fun(dp,s,t,i-1,j-1)+fun(dp,s,t,i-1,j);
        }
        return dp[i][j]=fun(dp,s,t,i-1,j);
    }
    public int numDistinct(String s, String t){
        int m=s.length();
        int n=t.length();
        int [][]dp=new int[m][n];
        for(int []row : dp){
            Arrays.fill(row,-1);
        }
        return fun(dp,s,t,m-1,n-1);
    }
}