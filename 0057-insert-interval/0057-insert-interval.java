class Solution{
    public int[][] insert(int[][] intervals, int[] newInterval){
        int idx=0;
        List<int[]>ans=new ArrayList<>();
        while(idx<intervals.length && newInterval[0]>intervals[idx][1]){
            ans.add(intervals[idx]);
            idx++;
        }
        int start=newInterval[0];
        int end=newInterval[1];
        while(idx<intervals.length && intervals[idx][0]<=end){
            start=Math.min(start,intervals[idx][0]);
            end=Math.max(end,intervals[idx][1]);
            idx++;
        }
        ans.add(new int[]{start,end});
        while(idx<intervals.length){
            ans.add(intervals[idx]);
            idx++;
        }
        return ans.toArray(new int[ans.size()][]);
    }
}