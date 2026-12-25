class Solution{
    public int[][] merge(int[][] intervals){
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        List<int[]>list=new ArrayList<>();
        for(int []row : intervals){
            if(list.isEmpty()){
                list.add(row);
            }
            else if(list.get(list.size()-1)[1]>=row[0]){
                list.get(list.size()-1)[1]=Math.max(list.get(list.size()-1)[1],row[1]);
            }
            else{
                list.add(row);
            }
        }
        int [][]ans=new int[list.size()][2];
        int idx=0;
        for(int []row : list){
            ans[idx][0]=row[0];
            ans[idx][1]=row[1];
            idx++;
        }
        return ans;
    }
}