class Solution{
    public boolean checkPerfectNumber(int num){
        int p=0;
        for(int i=1;i<num;i++){
            p+=(num%i==0)?i:0;
        }
        return p==num;
    }
}