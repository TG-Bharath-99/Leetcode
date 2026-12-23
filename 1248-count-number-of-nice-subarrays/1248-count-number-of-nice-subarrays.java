class Solution{
    int atMost(int []nums,int k){
        int ans=0;
        int odd=0;
        int left=0;
        for(int right=0;right<nums.length;right++){
            if(nums[right]%2==1) odd++;
            while(left<=right && odd>k){
                if(nums[left]%2==1) odd--;
                left++;
            }
            ans+=right-left+1;
        }
        return ans;
    }
    public int numberOfSubarrays(int[] nums, int k){
        return atMost(nums,k)-atMost(nums,k-1);
    }
}