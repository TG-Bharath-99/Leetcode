class Solution{
    public String replaceDigits(String s){
        StringBuilder sb=new StringBuilder();
        for(int i=1;i<s.length();i+=2){
            char ch=s.charAt(i-1);
            sb.append(ch);
            sb.append((char)(ch+(s.charAt(i)-'0')));
        }
        if(s.length()%2!=0){
            sb.append(s.charAt(s.length()-1));
        }
        return sb.toString();
    }
}