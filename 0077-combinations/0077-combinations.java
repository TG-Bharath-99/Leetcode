class Solution{
    void fun(List<Integer>temp,int n,int k,int idx){
        if(temp.size()==k){
            ans.add(new ArrayList<>(temp));
            return;
        }
        for(int i=idx;i<=n;i++){
            temp.add(i);
            fun(temp,n,k,i+1);
            temp.remove(Integer.valueOf(i));
        }
    }
    List<List<Integer>>ans=new ArrayList<>();
    public List<List<Integer>> combine(int n, int k){
        fun(new ArrayList<>(),n,k,1);
        return ans;
    }
}