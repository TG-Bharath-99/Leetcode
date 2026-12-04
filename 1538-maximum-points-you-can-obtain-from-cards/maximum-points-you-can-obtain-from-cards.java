class Solution{
    public int maxScore(int[] cardPoints, int k){
        int []prefix=new int[cardPoints.length];
        prefix[0]=cardPoints[0];
        for(int i=1;i<prefix.length;i++){
            prefix[i]=prefix[i-1]+cardPoints[i];
        }
        int n=prefix.length;
        if(k==n) return prefix[n-1];
        int ans=Math.max(prefix[k-1],prefix[n-1]-prefix[n-k-1]);
        for(int i=0;i<k;i++){
            ans=Math.max(ans,prefix[i]+prefix[n-1]-prefix[n-k+i]);
        }
        return ans;
    }
}