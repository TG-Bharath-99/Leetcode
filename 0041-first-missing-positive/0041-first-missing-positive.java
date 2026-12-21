class Solution{
    public int firstMissingPositive(int[] nums){
        int min=Integer.MAX_VALUE;
        Set<Integer>set=new HashSet<>();
        for(int i : nums){
            if(i>0){
                min=Math.min(min,i);
                set.add(i);
            }
        }
        if(min>1) return 1;
        while(set.contains(min+1)){
            min=min+1;
        }
        return min+1;
    }
}