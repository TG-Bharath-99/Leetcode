class Solution {
    public int[] prisonAfterNDays(int[] cells, int n) {
        int state = 0; 
        for (int cell : cells) {
            state = (state << 1 ) | cell; 
        } 
        
        if (n > 0) n = (n - 1) % 14 + 1; 
        
        while (n-- > 0) state = ~((state << 1) ^ (state >>> 1)) & 0x7E; 
        
        for (int i = 7; i >= 0; i--) {
            cells[i] = state & 1; 
            state >>>= 1; 
        } 
        
        return cells; 
    }
}