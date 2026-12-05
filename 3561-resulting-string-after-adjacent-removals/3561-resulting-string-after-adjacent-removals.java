class Solution{
    public String resultingString(String str){
        Stack<Character>s=new Stack<>();
        for(char ch : str.toCharArray()){
            if(s.isEmpty()){
                s.push(ch);
            }
            else if(Math.abs(s.peek()-ch)==1 || Math.abs(s.peek()-ch)==25){
                s.pop();
            }
            else{
                s.push(ch);
            }
        }
        StringBuilder sb=new StringBuilder();
        for(char ch : s){
            sb.append(ch);
        }
        return sb.toString();
    }
}