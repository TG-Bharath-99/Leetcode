class Solution{
    public List<Integer> findAnagrams(String s, String p){
        List<Integer>ans=new ArrayList<>();
        int []f1=new int[26];
        for(char ch : p.toCharArray()){
            f1[ch-'a']++;
        }
        int []f2=new int[26];
        int left=0;
        int k=p.length();
        for(int i=0;i<s.length();i++){
            if(i>=k){
                f2[s.charAt(left)-'a']--;
                left++;
            }
            f2[s.charAt(i)-'a']++;
            if(Arrays.equals(f1,f2)){
                ans.add(i-k+1);
            }
        }
        return ans;
    }
}