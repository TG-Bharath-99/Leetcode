class Solution{
    int ans=0;
    int fun(int [][]dp,int []nums1,int []nums2,int i,int j){
        if(i<0 || j<0) return 0;
        if(dp[i][j]!=-1) return dp[i][j];
        int r1=0;
        if(nums1[i]==nums2[j]){
            r1=1+fun(dp,nums1,nums2,i-1,j-1);
        }
        fun(dp,nums1,nums2,i-1,j);
        fun(dp,nums1,nums2,i,j-1);
        ans=Math.max(ans,r1);
        return dp[i][j]=r1;
    }
    public int findLength(int[] nums1, int[] nums2){
        int [][]dp=new int[nums1.length][nums2.length];
        for(int []row : dp){
            Arrays.fill(row,-1);
        }
        fun(dp,nums1,nums2,nums1.length-1,nums2.length-1);
        return ans;
    }
}