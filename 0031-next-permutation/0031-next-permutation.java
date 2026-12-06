class Solution{
    void reverse(int []nums,int i,int j){
        while(i<j){
            nums[i]=nums[i]+nums[j]-(nums[j]=nums[i]);
            i++;
            j--;
        }
    }
    public void nextPermutation(int[] nums){
        int pivot=-1;
        for(int i=nums.length-2;i>=0;i--){
            if(nums[i]<nums[i+1]){
                pivot=i;
                break;
            }
        }
        if(pivot>-1){
            for(int i=nums.length-1;i>=0;i--){
                if(nums[i]>nums[pivot]){
                    nums[i]=nums[i]+nums[pivot]-(nums[pivot]=nums[i]);
                    reverse(nums,pivot+1,nums.length-1);
                    break;
                }
            }
        }
        else{
            reverse(nums,0,nums.length-1);
        }
    }
}