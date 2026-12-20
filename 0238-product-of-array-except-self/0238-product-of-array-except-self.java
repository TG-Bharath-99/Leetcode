class Solution{
    public int[] productExceptSelf(int[] nums){
        int []prefix=new int[nums.length];
        prefix[0]=1;
        for(int i=1;i<nums.length;i++){
            prefix[i]=prefix[i-1]*nums[i-1];
        }
        int suffix=nums[nums.length-1];
        nums[nums.length-1]=prefix[nums.length-1];
        for(int i=nums.length-2;i>=0;i--){
            int k=nums[i];
            nums[i]=prefix[i]*suffix;
            suffix*=k;
        }
        return nums;
    }
}