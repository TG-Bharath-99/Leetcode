class Solution{
    void swap(int []nums,int left,int right){
        while(left<right){
            nums[left]=nums[left]+nums[right]-(nums[right]=nums[left]);
            left++;
            right--;
        }
    }
    public void rotate(int[] nums, int k){
        k%=nums.length;
        swap(nums,0,nums.length-k-1);
        swap(nums,nums.length-k,nums.length-1);
        swap(nums,0,nums.length-1);
    }
}