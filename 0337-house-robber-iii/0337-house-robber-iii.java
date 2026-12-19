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
    int fun(TreeNode root,Map<TreeNode,Integer>dp){
        if(root==null){
            return 0;
        }
        if(dp.containsKey(root)) return dp.get(root);
        int pick=root.val;
        int not_pick=0;
        if(root.left!=null){
            pick+=fun(root.left.left,dp)+fun(root.left.right,dp);
        }
        if(root.right!=null){
            pick+=fun(root.right.left,dp)+fun(root.right.right,dp);
        }
        not_pick=fun(root.left,dp)+fun(root.right,dp);
        dp.put(root,Math.max(pick,not_pick));
        return dp.get(root);
    }
    public int rob(TreeNode root){
        Map<TreeNode,Integer>dp=new HashMap<>();
        return fun(root,dp);
    }
}