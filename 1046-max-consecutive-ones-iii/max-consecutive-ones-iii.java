class Solution{
    public int longestOnes(int[] nums, int k){
        int zeroes=0;
        int ans=0;
        int left=0;
        for(int right=0;right<nums.length;right++){
            if(nums[right]==0) zeroes++;
            while(zeroes>k){
                if(nums[left++]==0) zeroes--;
            }
            ans=Math.max(ans,right-left+1);
        }
        return ans;
    }
}