class Solution{
    int fun(int [][][]dp,int []nums1,int []nums2,int i,int j,int status){
        if(i<0 || j<0) return 0;
        if(dp[i][j][status]!=-1) return dp[i][j][status];
        int r=0;
        if(status==1){
            if(nums1[i]==nums2[j]){
                return dp[i][j][status]=1+fun(dp,nums1,nums2,i-1,j-1,1);
            }
            return dp[i][j][status]=0;
        }
        if(nums1[i]==nums2[j]){
            r=1+fun(dp,nums1,nums2,i-1,j-1,1);
        }
        r=Math.max(r,Math.max(fun(dp,nums1,nums2,i,j-1,0),fun(dp,nums1,nums2,i-1,j,0)));
        return dp[i][j][status]=r;
    }
    public int findLength(int[] nums1, int[] nums2){
        int[][][] dp = new int[nums1.length][nums2.length][2];

for (int[][] matrix : dp) {
    for (int[] row : matrix) {
        Arrays.fill(row, -1);
    }
}
        return fun(dp,nums1,nums2,nums1.length-1,nums2.length-1,0);
    }
}