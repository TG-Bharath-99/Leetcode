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
    boolean one=false;
    public TreeNode pruneTree(TreeNode root){
        DFS(root);
        return (one==false)?null:root;
    }
    boolean DFS(TreeNode root){
        if(root==null) return false;
        if(root.val==1) one=true;
        boolean left=DFS(root.left);
        boolean right=DFS(root.right);
        if(!left && !right){
            root.left=null;
            root.right=null;
            return root.val==1;
        }
        if(left && right){
            return true;
        }
        if(left){
            root.right=null;
            return true;
        }
        if(right){
            root.left=null;
            return true;
        }
        return false;
    }
}