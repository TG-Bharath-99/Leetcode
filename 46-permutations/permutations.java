class Solution{
    void swap(int []nums,int i,int j){
        nums[i]=nums[i]+nums[j]-(nums[j]=nums[i]);
    }
    void fun(int []nums,int idx){
        if(idx==nums.length){
            List<Integer>temp=new ArrayList<>();
            for(int i : nums){
                temp.add(i);
            }
            ans.add(temp);
            return;
        }
        for(int i=idx;i<nums.length;i++){
            swap(nums,i,idx);
            fun(nums,idx+1);
            swap(nums,i,idx);
        }
    }
    List<List<Integer>>ans=new ArrayList<>();
    public List<List<Integer>> permute(int[] nums){
        fun(nums,0);
        return ans;
    }
}