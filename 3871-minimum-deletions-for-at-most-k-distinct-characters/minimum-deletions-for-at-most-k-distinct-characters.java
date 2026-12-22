class Solution{
    public int minDeletion(String s, int k){
        int []freq=new int[26];
        for(char ch : s.toCharArray()){
            freq[ch-'a']++;
        }
        Arrays.sort(freq);
        int e=0;
        for(int i : freq){
            if(i>0) e++;
        }
        if(e<=k) return 0;
        k=Math.abs(k-e);
        int ans=0;
        for(int i : freq){
            if(k==0) break;
            if(i>0){
                ans+=i;
                k--;
            }
        }
        return ans;
    }
}