class Solution{
    public int maxProduct(int[] nums){
        int max=1;
        int min=1;
        int p=Integer.MIN_VALUE;
        for(int i : nums){
            if(i<0){
                int temp=max;
                max=min;
                min=temp;
            }
            max=Math.max(i,i*max);
            min=Math.min(i,i*min);
            p=Math.max(p,max);
        }
        return p;
    }
}