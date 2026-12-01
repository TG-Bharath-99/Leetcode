class Solution{
    public boolean isUgly(int n){
        if(n<=0) return false;
        while(n>1){
            int fact=0;
            if(fact==0){
                fact=(n%2==0)?2:0;
            }
            if(fact==0){
                fact=(n%3==0)?3:0;
            }
            if(fact==0){
                fact=(n%5==0)?5:0;
            }
            if(fact==0) return false;
            while(n%fact==0){
                n/=fact;
            }
        }
        return true;
    }
}