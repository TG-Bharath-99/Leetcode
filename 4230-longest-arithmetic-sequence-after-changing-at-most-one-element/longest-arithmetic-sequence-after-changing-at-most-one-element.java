class Solution{
    public int longestArithmetic(int[] nums){
        int n=nums.length;
        int []prefix=new int[n];
        prefix[0]=1;
        prefix[1]=2;
        for(int i=2;i<n;i++){
            if(nums[i-1]-nums[i-2]==nums[i]-nums[i-1]){
                prefix[i]=1+prefix[i-1];
            } 
            else{
                prefix[i]=2;
            } 
        }
        int []suffix=new int[n];
        suffix[n-1]=1;
        suffix[n-2]=2;
        for(int i=n-3;i>=0;i--){
            if(nums[i+1]-nums[i+2]==nums[i]-nums[i+1]){
                suffix[i]=1+suffix[i+1];
            }
            else{
                suffix[i]=2;
            }
        }
        int ans=0;
        ans=Math.max(prefix[n-2]+1,suffix[1]+1);
        for(int i=1;i<n-1;i++){
            ans=Math.max(ans,prefix[i-1]+1);
            ans=Math.max(ans,suffix[i+1]+1);
            int gap=(nums[i+1]-nums[i-1]);
            if(gap%2==0){
                int diff=gap/2;
                int left=1;
                int right=1;
                if(i>=2 && nums[i-1]-nums[i-2]==diff){
                    left=prefix[i-1];
                }
                if(i<n-2 && nums[i+2]-nums[i+1]==diff){
                    right=suffix[i+1];
                }
                ans=Math.max(ans,left+1+right);
            }
        }
        return ans;
    }
}