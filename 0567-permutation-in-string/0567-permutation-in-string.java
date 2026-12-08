class Solution{
    public boolean checkInclusion(String s1, String s2){
        int []f1=new int[26];
        int []f2=new int[26];
        for(char ch : s1.toCharArray()){
            f1[ch-'a']++;
        }
        int left=0;
        int k=s1.length();
        for(int right=0;right<s2.length();right++){
            char r_ch=s2.charAt(right);
            while(right-left+1>k){
                char l_ch=s2.charAt(left);
                f2[l_ch-'a']--;
                left++;
            }
            f2[r_ch-'a']++;
            if(Arrays.equals(f1,f2)) return true;
        }
        return false;
    }
}