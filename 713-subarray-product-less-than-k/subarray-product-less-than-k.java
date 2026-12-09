class Solution{
    public int numSubarrayProductLessThanK(int[] nums, int k){
        int left=0;
        int ans=0;
        int p=1;
        for(int right=0;right<nums.length;right++){
            p*=nums[right];
            while(left<=right && p>=k){
                p/=nums[left++];
            }
            ans+=(right-left+1);
        }
        return ans;
    }
}