class Solution{
    public String resultingString(String s){
        char []arr=new char[s.length()];
        int top=-1;
        for(char ch : s.toCharArray()){
            if(top>=0 && (Math.abs(arr[top]-ch)==1 || Math.abs(arr[top]-ch)==25)){
                top--;
            }
            else{
                arr[++top]=ch;
            }
        }
        return new String(arr,0,top+1);
    }
}