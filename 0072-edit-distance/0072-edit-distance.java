class Solution{
    int fun(int [][]dp,String s1,String s2,int i,int j){
        if(i<0) return j+1;
        if(j<0) return i+1;
        if(dp[i][j]!=-1) return dp[i][j];
        if(s1.charAt(i)==s2.charAt(j)){
            return dp[i][j]=fun(dp,s1,s2,i-1,j-1);
        }
        int insert=1+fun(dp,s1,s2,i,j-1);
        int delete=1+fun(dp,s1,s2,i-1,j);
        int replace=1+fun(dp,s1,s2,i-1,j-1);
        return dp[i][j]=Math.min(insert,Math.min(delete,replace));
    }
    public int minDistance(String word1, String word2){
        int m=word1.length();
        int n=word2.length();
        int [][]dp=new int[m][n];
        for(int []row : dp){
            Arrays.fill(row,-1);
        }
        return fun(dp,word1,word2,m-1,n-1);
    }
}