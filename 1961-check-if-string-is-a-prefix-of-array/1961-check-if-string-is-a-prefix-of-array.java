class Solution{
    public boolean isPrefixString(String s, String[] words){
        for(String temp : words){
            if(s.isEmpty()) break;
            if(!s.startsWith(temp)) return false;
            s=s.substring(temp.length());
        }
        return s.isEmpty();
    }
}