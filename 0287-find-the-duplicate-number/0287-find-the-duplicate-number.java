class Solution{
    public int findDuplicate(int[] nums){
        int idx=0;
        Set<Integer>set=new HashSet<>();
        while(!set.contains(nums[idx])){
            set.add(nums[idx]);
            idx=nums[idx];
        }
        return nums[idx];
    }
}