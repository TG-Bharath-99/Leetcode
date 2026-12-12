class Solution{
    public long maxProduct(int[] nums){
        int f=0;
        int s=0;
        for(int i : nums){
            if(Math.abs(i)>=Math.abs(f)){
                s=f;
                f=i;
            }
            else if(Math.abs(i)>=Math.abs(s)){
                s=i;
            }
        }
        long ans=(long)f*s;
        return ans<0?ans*-100000:ans*100000;
    }
}