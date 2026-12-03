class Solution {
    public int reverseBits(int n) {
        for(int i=0;i<16;i++){
            if(((n & (1 << i)) != 0) != ((n & (1 << (31-i))) != 0)){
                n ^= (1 << i);
                n ^= (1 << (31-i));
            }
        }
        return n;
    }
}