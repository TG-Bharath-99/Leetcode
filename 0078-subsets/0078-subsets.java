class Solution{
    List<List<Integer>>ans=new ArrayList<>();
    void fun(int []nums,int n,List<Integer>temp){
        if(n<0) return;
        temp.add(nums[n]);
        fun(nums,n-1,temp);
        ans.add(new ArrayList<>(temp));
        temp.remove(Integer.valueOf(nums[n]));
        fun(nums,n-1,temp);
    }
    public List<List<Integer>> subsets(int[] nums){
        ans.add(new ArrayList<>());
        fun(nums,nums.length-1,new ArrayList<>());
        return ans;
    }
}