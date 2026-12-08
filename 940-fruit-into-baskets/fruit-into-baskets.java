class Solution{
    public int totalFruit(int[] fruits){
        Map<Integer,Integer>map=new HashMap<>();
        int left=0;
        int ans=0;
        for(int right=0;right<fruits.length;right++){
            int f=fruits[right];
            map.put(f,map.getOrDefault(f,0)+1);
            while(map.size()>2){
                int r=fruits[left++];
                map.put(r,map.get(r)-1);
                if(map.get(r)==0) map.remove(r);
            }
            ans=Math.max(ans,right-left+1);
        }
        return ans;
    }
}