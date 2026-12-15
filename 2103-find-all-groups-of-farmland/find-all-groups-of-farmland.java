class Solution{
    boolean [][]visited;
    List<int[]>ans=new ArrayList<>();
    int r1=-1,c1=-1;
    void visit(int [][]land,int i,int j){
        if(i>=land.length || j>=land[0].length || land[i][j]==0 || visited[i][j]) return;
        visited[i][j]=true;
        if(land[i][j]==1 && (i==0 || land[i-1][j]==0) && (j==0 || land[i][j-1]==0)){
            r1=i;
            c1=j;
        }
        if(land[i][j]==1 && (i==land.length-1 || land[i+1][j]==0) && (j==land[0].length-1 || land[i][j+1]==0)){
            ans.add(new int[]{r1,c1,i,j});
            r1=-1;
            c1=-1;
            return;
        }
        visit(land,i,j+1);
        visit(land,i+1,j);
    }
    public int[][] findFarmland(int[][] land){
        visited=new boolean[land.length][land[0].length];
        for(int i=0;i<land.length;i++){
            for(int j=0;j<land[0].length;j++){
                if(!visited[i][j]){
                    visit(land,i,j);
                }
            }
        }
        return ans.toArray(new int[ans.size()][]);
    }
}