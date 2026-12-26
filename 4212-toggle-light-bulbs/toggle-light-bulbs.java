class Solution{
    public List<Integer> toggleLightBulbs(List<Integer> bulbs){
        Collections.sort(bulbs);
        boolean []arr=new boolean[101];
        for(int i : bulbs){
            arr[i]=!arr[i];
        }
        List<Integer>ans=new ArrayList<>();
        for(int i : bulbs){
            if(arr[i]){
                if(ans.isEmpty() || ans.get(ans.size()-1)!=i) ans.add(i);
            }
        }
        return ans;
    }
}