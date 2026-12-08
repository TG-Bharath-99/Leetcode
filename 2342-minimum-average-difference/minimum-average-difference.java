class Solution{
    public int minimumAverageDifference(int[] nums){
        int ans=0;
        long ans_avg=Integer.MAX_VALUE;
        long []prefix=new long[nums.length];
        prefix[0]=nums[0];
        for(int i=1;i<nums.length;i++){
            prefix[i]=prefix[i-1]+nums[i];
        }
        int n=nums.length;
        long avg=0;
        for(int i=0;i<nums.length;i++){
            long left_avg=prefix[i]/(i+1);
            long right_avg=(i==n-1)?0:(prefix[n-1]-prefix[i])/(n-i-1);
            avg=Math.abs(left_avg-right_avg);
            if(avg<ans_avg){
                ans=i;
                ans_avg=avg;
            }
        }
        return ans==Integer.MAX_VALUE?0:ans;
    }
}