class Solution{
    int fun(int []nums,int [][]dp,int n,int target,int sum){
        if(n<0){
            return target==0?1:0;
        }
        if(target<-sum || target>sum) return 0;
        if(dp[n][target+sum]!=-1) return dp[n][target+sum];
        int take=fun(nums,dp,n-1,target+nums[n],sum);
        int not_take=fun(nums,dp,n-1,target-nums[n],sum);
        return dp[n][target+sum]=take+not_take;
    }
    public int findTargetSumWays(int[] nums, int target){
        int sum=0;
        for(int i : nums) sum+=i;
        int [][]dp=new int[nums.length][2*sum+1];
        for(int []row : dp){
            Arrays.fill(row,-1);
        }
        return fun(nums,dp,nums.length-1,target,sum);
    }
}