class Solution{
    int fun(int [][]dp,String word1,String word2,int m,int n){
        if(m<0 || n<0) return 0;
        if(dp[m][n]!=-1) return dp[m][n];
        char c1=word1.charAt(m);
        char c2=word2.charAt(n);
        if(c1==c2){
            return dp[m][n]=1+fun(dp,word1,word2,m-1,n-1);
        }
        return dp[m][n]=Math.max(fun(dp,word1,word2,m,n-1),fun(dp,word1,word2,m-1,n));
    }
    public int longestCommonSubsequence(String text1, String text2){
        int m=text1.length();
        int n=text2.length();
        int [][]dp=new int[m][n];
        for(int []row : dp){
            Arrays.fill(row,-1);
        }
        return fun(dp,text1,text2,m-1,n-1);
    }
}