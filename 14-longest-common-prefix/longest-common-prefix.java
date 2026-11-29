class Solution{
    public String longestCommonPrefix(String[] strs){
        if(strs.length==0) return "";
        if(strs.length==1) return strs[0];
        String ans="";
        String temp="";
        for(int i=0;i<strs[0].length();i++){
            temp+=strs[0].charAt(i);
            for(int j=1;j<strs.length;j++){
                if(!strs[j].startsWith(temp)) return ans;
            }
            ans=temp;
        }
        return ans;
    }
}