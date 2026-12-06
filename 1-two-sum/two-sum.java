class Solution{
    public int[] twoSum(int[] nums, int target){
        Map<Integer,Integer>map=new HashMap<>();
        //map.put(0,1);
        for(int i=0;i<nums.length;i++){
            int k=target-nums[i];
            if(map.containsKey(k)){
                return new int[]{i,map.get(k)};
            }
            map.put(nums[i],i);
        }
        return new int[]{-1,-1};
    }
}