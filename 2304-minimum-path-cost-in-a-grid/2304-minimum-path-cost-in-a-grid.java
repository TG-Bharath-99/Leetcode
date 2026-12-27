class Solution{
    int fun(int [][]grid,int [][]moveCost,int i,int j,int [][]dp){
        if(j<0) return Integer.MAX_VALUE/2;
        if(i==0) return grid[i][j];
        if(dp[i][j]!=-1) return dp[i][j];
        int ans=Integer.MAX_VALUE/2;
        for(int x=grid[0].length-1;x>=0;x--){
            ans=Math.min(ans,grid[i][j]+moveCost[grid[i-1][x]][j]+fun(grid,moveCost,i-1,x,dp));
        }
        return dp[i][j]=ans;
    }
    public int minPathCost(int[][] grid, int[][] moveCost){
        int m=grid.length;
        int n=grid[0].length;
        int [][]dp=new int[m][n];
        for(int []row : dp){
            Arrays.fill(row,-1);
        }
        int ans=Integer.MAX_VALUE;
        for(int j=grid[0].length-1;j>=0;j--){
            ans=Math.min(ans,fun(grid,moveCost,m-1,j,dp));
        }
        return ans;
    }
}