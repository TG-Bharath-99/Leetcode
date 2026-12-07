class Solution{
    public int minimumBuckets(String hamsters){
        int last=-2;
        int ans=0;
        int n=hamsters.length();
        for(int i=0;i<n;i++){
            char curr=hamsters.charAt(i);
            char prev=(i>0)?hamsters.charAt(i-1):'H';
            char next=(i<n-1)?hamsters.charAt(i+1):'H';
            if(curr=='.') continue;
            if(last==i-1) continue;
            if(next=='.'){
                last=i+1;
                ans++;
            }
            else if(prev=='.'){
                last=i-1;
                ans++;
            }
            else return -1;
        }
        return ans;
    }
}