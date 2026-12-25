class Solution{
    public int[] maxSlidingWindow(int[] nums, int k){
        int n=nums.length;
        int []ans=new int[n-k+1];
        int idx=0;
        PriorityQueue<int[]>pq=new PriorityQueue<>((a,b)->(b[0]-a[0]));
        int left=0;
        for(int right=0;right<n;right++){
            pq.offer(new int[]{nums[right],right});
            if(right-left+1==k){
                while(!pq.isEmpty() && pq.peek()[1]<left) pq.poll();
                ans[idx++]=pq.peek()[0];
                left++;
            }
        }
        return ans;
    }
}