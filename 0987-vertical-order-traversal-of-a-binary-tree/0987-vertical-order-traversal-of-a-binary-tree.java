/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution{
    Map<Integer,List<int[]>>map=new TreeMap<>();
    public List<List<Integer>> verticalTraversal(TreeNode root){
        List<List<Integer>>ans=new ArrayList<>();
        if(root==null) return ans;
        DFS(root,0,0);
        for(List<int[]>list : map.values()){
            list.sort((a,b)->{
                if(a[0]!=b[0]) return a[0]-b[0];
                return a[1]-b[1];
            });
        List<Integer>temp=new ArrayList<>();
        for(int []arr : list) temp.add(arr[1]);
        ans.add(temp);
        }
        return ans;
    }
    void DFS(TreeNode root,int h,int row){
        if(root==null) return;
        if(!map.containsKey(h)){
            map.put(h,new ArrayList<>());
        }
        map.get(h).add(new int[]{row,root.val});
        DFS(root.left,h-1,row+1);
        DFS(root.right,h+1,row+1);
    }
}