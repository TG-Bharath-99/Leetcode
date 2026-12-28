class Solution{
    void fun(int []nums,int i,int n,int []dp,int []hash){
        if(i<0) return;
        if(nums[n]%nums[i]==0 && dp[n]<1+dp[i]){
            dp[n]=1+dp[i];
            hash[n]=i;
        }
        fun(nums,i-1,n,dp,hash);
    }
    public List<Integer> largestDivisibleSubset(int[] nums){
        Arrays.sort(nums);
        int []dp=new int[nums.length];
        Arrays.fill(dp,1);
        int []hash=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            hash[i]=i;
        }
        for(int i=1;i<nums.length;i++){
            fun(nums,i-1,i,dp,hash);
        }
        int max=0;
        for(int i=0;i<dp.length;i++){
            if(dp[i]>dp[max]){
                max=i;
            }
        }
        List<Integer>ans=new ArrayList<>();
        while(hash[max]!=max){
            ans.add(nums[max]);
            max=hash[max];
        }
        ans.add(nums[max]);
        return ans;
    }
}