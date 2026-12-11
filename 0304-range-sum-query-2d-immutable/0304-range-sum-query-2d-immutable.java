class NumMatrix{
    int [][]prefix;
    public NumMatrix(int[][] matrix){
        prefix=new int[matrix.length][matrix[0].length];
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                int up=0;
                int side=0;
                int diagonal=0;
                if(i>0) up=prefix[i-1][j];
                if(j>0) side=prefix[i][j-1];
                if(i>0 && j>0) diagonal=prefix[i-1][j-1];
                prefix[i][j]=matrix[i][j]+up+side-diagonal;
            }
        }
    }
    
    public int sumRegion(int row1, int col1, int row2, int col2){
        int total=prefix[row2][col2];
        int up=row1>0?prefix[row1-1][col2]:0;
        int side=col1>0?prefix[row2][col1-1]:0;
        int diagonal=(row1>0 && col1>0)?prefix[row1-1][col1-1]:0;
        return total-up-side+diagonal;
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */