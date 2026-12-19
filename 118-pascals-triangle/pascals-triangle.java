class Solution{
    public List<List<Integer>> generate(int numRows){
        List<List<Integer>>ans=new ArrayList<>();
        List<Integer>temp=new ArrayList<>();
        temp.add(1);
        ans.add(new ArrayList<>(temp));
        for(int i=2;i<=numRows;i++){
            temp=new ArrayList<>();
            List<Integer>l=ans.get(ans.size()-1);
            for(int j=0;j<i;j++){
                if(j==0 || j==i-1){
                    temp.add(1);
                }
                else{
                    temp.add(l.get(j-1)+l.get(j));
                }
            }
            ans.add(new ArrayList<>(temp));
        }
        return ans;
    }
}