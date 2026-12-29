class Solution{
    public int findShortestSubArray(int[] nums){
        Map<Integer,Integer>map=new HashMap<>();
        for(int i : nums){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        int freq=0;
        for(int i : map.keySet()){
            freq=Math.max(freq,map.get(i));
        }
        int ans=nums.length;
        for(int num : map.keySet()){
            if(map.get(num)==freq){
                int s=-1,e=-1;
                for (int i = 0; i < nums.length; i++) {
                    if (nums[i] == num) {
                        s = i;
                        break;
                    }
                }
                for (int i = nums.length - 1; i >= 0; i--) {
                    if (nums[i] == num) {
                        e = i;
                        break;
                    }
                }
                ans=Math.min(ans,e-s+1);
            }
        }
        return ans;
    }
}