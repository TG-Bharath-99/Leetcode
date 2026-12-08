class Solution{
    public int longestConsecutive(int[] nums){
        Set<Integer>set=new HashSet<>();
        for(int i : nums) set.add(i);
        int ans=0;
        for(int i : set){
            if(set.contains(i-1)) continue;
            int temp=0;
            int num=i;
            while(set.contains(num)){
                temp++;
                ans=Math.max(ans,temp);
                num++;
            }
        }
        return ans;
    }
}